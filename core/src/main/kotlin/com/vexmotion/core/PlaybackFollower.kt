package com.vexmotion.core

/**
 * Pengikut pemutaran: sesuatu yang berjalan mengikuti jam pemutar (mis. audio). Pemutar memanggilnya dari thread
 * pemutar, jadi implementasi tidak boleh memblokir.
 */
interface PlaybackFollower {
    /**
     * Pemutaran dimulai dari [positionUs]. [clockUs] mengembalikan posisi pemutar saat ini (jam dinding, aman dipanggil dari
     * thread mana pun) sehingga pengikut bisa mengoreksi selisih waktunya sendiri.
     */
    fun onPlay(positionUs: Long, clockUs: () -> Long)

    /** Pemutaran berhenti (jeda, lompat, akhir timeline, atau pemutar dilepas). */
    fun onPause()
}
