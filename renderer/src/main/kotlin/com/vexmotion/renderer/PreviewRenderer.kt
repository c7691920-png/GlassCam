package com.vexmotion.renderer

import android.graphics.Bitmap
import android.opengl.GLSurfaceView
import android.os.Handler
import android.view.Surface
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10

/**
 * Penggambar preview di [GLSurfaceView]: membungkus [GlCompositor]. Fungsi publik boleh dipanggil dari thread mana pun
 * (dijalankan di thread GL lewat queueEvent); semua penggambaran ada di [GlCompositor].
 */
internal class PreviewRenderer(
    private val glView: GLSurfaceView,
    main: Handler,
    onError: (String) -> Unit,
    onSurface: (id: String, surface: Surface, gate: FrameGate) -> Unit,
) : GLSurfaceView.Renderer {
    private val comp = GlCompositor(
        main, onError, onSurface,
        requestRender = { glView.requestRender() },
        postGl = { block -> glView.queueEvent(Runnable { block() }) },
        autoConsume = true,
    )

    val perf: PerfStats get() = comp.perf

    fun setCanvas(w: Int, h: Int) = glView.queueEvent { comp.setCanvas(w, h) }
    fun declare(id: String, isVideo: Boolean, w: Int, h: Int) = glView.queueEvent { comp.declare(id, isVideo, w, h) }
    fun declareShape(id: String) = glView.queueEvent { comp.declareShape(id) }
    fun setShapeRaster(id: String, r: ShapeRaster?) = glView.queueEvent { comp.setShapeRaster(id, r) }
    fun setMaskRaster(id: String, b: Bitmap?) = glView.queueEvent { comp.setMaskRaster(id, b) }
    fun setBitmap(id: String, b: Bitmap) = glView.queueEvent { comp.setBitmap(id, b) }
    fun resetFrame(id: String) = glView.queueEvent { comp.resetFrame(id) }
    fun setDrawList(items: List<DrawItem>) = glView.queueEvent { comp.setDrawList(items) }
    fun removeSlot(id: String) = glView.queueEvent { comp.removeSlot(id) }
    fun markGlLost() = glView.queueEvent { comp.markGlLost() }
    fun releaseAll() = glView.queueEvent { comp.releaseAll() }

    override fun onSurfaceCreated(gl: GL10?, config: EGLConfig?) = comp.onContextCreated()
    override fun onSurfaceChanged(gl: GL10?, width: Int, height: Int) = comp.setSurfaceSize(width, height)
    override fun onDrawFrame(gl: GL10?) = comp.drawFrame()
}
