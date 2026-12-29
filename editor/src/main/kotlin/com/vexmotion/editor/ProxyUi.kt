package com.vexmotion.editor

enum class ProxyState { PENDING, READY, FAILED }

/** Keadaan proxy satu media: [progress] 0..1 hanya berarti saat [PENDING]. */
data class ProxyInfo(val state: ProxyState, val progress: Float = 0f)
