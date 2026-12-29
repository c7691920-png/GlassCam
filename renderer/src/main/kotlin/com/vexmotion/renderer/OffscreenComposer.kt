package com.vexmotion.renderer

import android.opengl.EGL14
import android.opengl.EGLConfig
import android.opengl.EGLContext
import android.opengl.EGLDisplay
import android.opengl.EGLExt
import android.opengl.EGLSurface
import android.os.Handler
import android.os.HandlerThread
import android.view.Surface
import com.vexmotion.effects.EffectRuntime
import com.vexmotion.media.ImageLoader
import java.util.concurrent.Semaphore
import kotlin.math.max
import kotlin.math.min

/**
 * Menggambar komposisi proyek ke [output] (biasanya Surface masukan encoder video) pada resolusi keluaran, memakai kode gambar
 * yang sama dengan preview ([GlCompositor]): transform, mask, dan efek. Seluruh metode harus dipanggil dari SATU thread:
 * konteks EGL dibuat dan dipakai di thread itu. Layer video didekode berurutan oleh [ExportVideoSource] (frame-akurat, tanpa
 * jam waktu-nyata), jadi ekspor bisa lebih cepat atau lebih lambat dari waktu-nyata.
 *
 * Ukuran kanvas proyek ([canvasW] x [canvasH]) dipetakan penuh ke [outW] x [outH]; ukuran keluaran sebaiknya sebanding dengan kanvas.
 * [onWarning] dipanggil (mungkin dari thread lain) untuk masalah yang tidak menghentikan ekspor.
 */
class OffscreenComposer(
    private val output: Surface,
    private val outW: Int,
    private val outH: Int,
    private val canvasW: Int,
    private val canvasH: Int,
    private val layers: List<CompLayer>,
    private val onWarning: (String) -> Unit,
) {
    private var display: EGLDisplay = EGL14.EGL_NO_DISPLAY
    private var context: EGLContext = EGL14.EGL_NO_CONTEXT
    private var eglSurface: EGLSurface = EGL14.EGL_NO_SURFACE
    private var comp: GlCompositor? = null
    private val cbThread = HandlerThread("vex-export-cb").also { it.start() }
    private val arrived = HashMap<String, Semaphore>()
    private val sources = HashMap<String, ExportVideoSource>()
    private val finished = HashSet<String>()
    private val quadRects = HashMap<String, FloatArray>()

    /** Menyiapkan EGL, slot render, dan isi semua layer (gambar, bentuk, teks, mask). */
    fun prepare() {
        initEgl()
        val c = GlCompositor(
            main = Handler(cbThread.looper), onError = onWarning, onSurface = { _, _, _ -> },
            requestRender = { }, postGl = { it() }, autoConsume = false,
        )
        comp = c
        c.onContextCreated()
        c.setSurfaceSize(outW, outH)
        c.setCanvas(canvasW, canvasH)
        c.frameAvailable = { id -> arrived[id]?.release() }
        // anggaran memori gambar lebih longgar daripada preview (ekspor butuh detail), tetapi tetap terbatas bila gambar banyak
        val imageCount = layers.filter { !it.audioOnly && !it.isVideo && !it.isShape && !it.isText }.mapNotNull { it.file?.path }.distinct().size
        val imageSide = max(ImageBudget.maxSide(imageCount, EXPORT_IMAGE_PIXELS), min(2560, max(outW, outH)))
        for (l in layers) {
            if (l.audioOnly) continue
            when {
                l.isVideo -> { c.declare(l.id, true, l.width, l.height); arrived[l.id] = Semaphore(0) }
                l.isShape -> { c.declareShape(l.id); publish(c, l.id, l.shape?.let { ShapeRasterizer.render(it) }) }
                l.isText -> { c.declareShape(l.id); publish(c, l.id, l.text?.let { TextRasterizer.render(it) }) }
                else -> {
                    c.declare(l.id, false, l.width, l.height)
                    val f = l.file
                    val bmp = f?.let { ImageLoader.load(it, imageSide) }
                    if (bmp == null) onWarning("Gambar \"${f?.name ?: l.id}\" tidak bisa dibuka; dilewati.") else c.setBitmap(l.id, bmp)
                }
            }
            buildMask(c, l)
        }
    }

    private fun publish(c: GlCompositor, id: String, r: ShapeRaster?) {
        if (r != null) quadRects[id] = floatArrayOf(r.offX, r.offY, r.wUnits, r.hUnits)
        c.setShapeRaster(id, r)
    }

    private fun buildMask(c: GlCompositor, l: CompLayer) {
        if (l.masks.none { it.isActive }) return
        val q = if (l.isShape || l.isText) quadRects[l.id]
        else if (l.width > 0 && l.height > 0) {
            val fit = min(canvasW.toFloat() / l.width, canvasH.toFloat() / l.height)
            floatArrayOf(0f, 0f, l.width * fit, l.height * fit)
        } else null
        if (q != null) c.setMaskRaster(l.id, MaskRasterizer.render(l.masks, q[0], q[1], q[2], q[3]))
    }

    /**
     * Menggambar frame untuk waktu timeline [timeUs] lalu menyerahkannya ke encoder dengan waktu tampil [presentationNs].
     * Menunggu bila encoder belum siap menerima frame (eglSwapBuffers memblokir).
     */
    fun renderFrame(timeUs: Long, presentationNs: Long) {
        val c = checkNotNull(comp) { "prepare() belum dipanggil" }
        for (l in layers) {
            if (!l.isVideo || l.audioOnly || l.id in finished) continue
            val active = timeUs >= l.startUs && timeUs < l.endUs
            val src = sources[l.id]
            if (active) {
                val s = src ?: openSource(c, l) ?: continue
                s.advanceTo(l.inUs + (timeUs - l.startUs))
            } else if (src != null && timeUs >= l.endUs) { // lewat akhir layer: bebaskan decoder
                src.close(); sources.remove(l.id); finished += l.id
            }
        }
        c.setDrawList(
            layers.filter { !it.audioOnly && timeUs >= it.startUs && timeUs < it.endUs }
                .map { DrawItem(it.id, it.transform.at(timeUs), EffectRuntime.evaluateAll(it.effects, timeUs, it.startUs)) },
        )
        c.drawFrame(letterbox = false)
        EGLExt.eglPresentationTimeANDROID(display, eglSurface, presentationNs)
        check(EGL14.eglSwapBuffers(display, eglSurface)) { "eglSwapBuffers gagal (0x${Integer.toHexString(EGL14.eglGetError())})" }
    }

    private fun openSource(c: GlCompositor, l: CompLayer): ExportVideoSource? = try {
        ExportVideoSource(l, c, arrived.getValue(l.id), onWarning).also { sources[l.id] = it }
    } catch (e: Exception) {
        finished += l.id // jangan coba lagi tiap frame
        onWarning("Video \"${l.file?.name ?: l.id}\" tidak bisa didekode (${e.message}); layer ini dilewati.")
        null
    }

    fun release() {
        sources.values.forEach { it.close() }
        sources.clear()
        try { comp?.releaseAll() } catch (e: Exception) { }
        comp = null
        if (display != EGL14.EGL_NO_DISPLAY) {
            EGL14.eglMakeCurrent(display, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT)
            if (eglSurface != EGL14.EGL_NO_SURFACE) EGL14.eglDestroySurface(display, eglSurface)
            if (context != EGL14.EGL_NO_CONTEXT) EGL14.eglDestroyContext(display, context)
            EGL14.eglTerminate(display)
        }
        display = EGL14.EGL_NO_DISPLAY; context = EGL14.EGL_NO_CONTEXT; eglSurface = EGL14.EGL_NO_SURFACE
        cbThread.quitSafely()
    }

    private fun initEgl() {
        display = EGL14.eglGetDisplay(EGL14.EGL_DEFAULT_DISPLAY)
        check(display != EGL14.EGL_NO_DISPLAY) { "EGL tidak tersedia" }
        val ver = IntArray(2)
        check(EGL14.eglInitialize(display, ver, 0, ver, 1)) { "eglInitialize gagal" }
        val attribs = intArrayOf(
            EGL14.EGL_RED_SIZE, 8, EGL14.EGL_GREEN_SIZE, 8, EGL14.EGL_BLUE_SIZE, 8, EGL14.EGL_ALPHA_SIZE, 8,
            EGL14.EGL_RENDERABLE_TYPE, EGL14.EGL_OPENGL_ES2_BIT,
            EGL_RECORDABLE_ANDROID, 1, // surface masukan encoder
            EGL14.EGL_NONE,
        )
        val configs = arrayOfNulls<EGLConfig>(1)
        val n = IntArray(1)
        check(EGL14.eglChooseConfig(display, attribs, 0, configs, 0, 1, n, 0) && n[0] > 0) { "konfigurasi EGL tidak ditemukan" }
        val cfg = configs[0]
        context = EGL14.eglCreateContext(display, cfg, EGL14.EGL_NO_CONTEXT, intArrayOf(EGL14.EGL_CONTEXT_CLIENT_VERSION, 2, EGL14.EGL_NONE), 0)
        check(context != EGL14.EGL_NO_CONTEXT) { "konteks EGL gagal dibuat" }
        eglSurface = EGL14.eglCreateWindowSurface(display, cfg, output, intArrayOf(EGL14.EGL_NONE), 0)
        check(eglSurface != EGL14.EGL_NO_SURFACE) { "surface EGL gagal dibuat" }
        check(EGL14.eglMakeCurrent(display, eglSurface, eglSurface, context)) { "eglMakeCurrent gagal" }
    }

    private companion object {
        const val EGL_RECORDABLE_ANDROID = 0x3142
        const val EXPORT_IMAGE_PIXELS = 96_000_000.0
    }
}
