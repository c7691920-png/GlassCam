package com.vexmotion.renderer

/** Satu frame hasil dekode: waktu tampilnya di sumber dan pegangan buffer decoder (milik pemanggil). */
internal class DecodedFrame(val ptsUs: Long, val handle: Int)

/** Aliran frame hasil dekode berurutan menurut waktu tampil. [next] null = aliran habis. */
internal fun interface FrameFeed { fun next(): DecodedFrame? }

/** Tindakan atas sebuah frame: [show] menampilkannya (mis. dirender ke tekstur), [drop] membuangnya. Setiap frame tepat satu kali salah satunya. */
internal interface FrameSink {
    fun show(frame: DecodedFrame)
    fun drop(frame: DecodedFrame)
}

/**
 * Memilih frame sumber untuk ekspor, yang berjalan maju secara berurutan (tanpa memutar waktu): untuk tiap waktu target, frame
 * yang tampil adalah frame terakhir dengan pts <= target. Bila target mendahului semua frame, frame pertama yang tampil.
 * Setelah aliran habis, frame terakhir tetap tampil.
 *
 * Satu frame terakhir yang belum diputuskan ditahan ("pending"), karena baru setelah melihat frame sesudahnya diketahui apakah
 * frame ini yang harus tampil atau dilewati. Jadi paling banyak dua buffer decoder tertahan sekaligus.
 * Waktu target harus tidak menurun antar panggilan [advanceTo].
 */
internal class FramePicker(private val feed: FrameFeed, private val sink: FrameSink) {
    private var pending: DecodedFrame? = null
    private var ended = false

    /** pts frame yang sedang tampil, [Long.MIN_VALUE] bila belum ada. */
    var shownPts: Long = Long.MIN_VALUE
        private set

    private fun pull(): DecodedFrame? {
        if (ended) return null
        val f = feed.next()
        if (f == null) ended = true
        return f
    }

    /** Mengejar [targetUs]. Mengembalikan true bila ada frame baru yang ditampilkan. */
    fun advanceTo(targetUs: Long): Boolean {
        while (true) {
            val p = pending ?: pull().also { pending = it } ?: return false
            if (p.ptsUs > targetUs && shownPts != Long.MIN_VALUE) return false // frame depan masih di masa depan
            val after = pull()
            pending = after
            if (after != null && after.ptsUs <= targetUs) { sink.drop(p); continue }
            sink.show(p)
            shownPts = p.ptsUs
            return true
        }
    }

    /** Membuang frame yang masih tertahan (dipanggil sebelum decoder ditutup). */
    fun close() {
        pending?.let { sink.drop(it) }
        pending = null
    }
}
