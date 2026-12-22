package com.glasscam.app

import androidx.camera.core.resolutionselector.*
import androidx.camera.video.*
import androidx.camera.view.LifecycleCameraController

/** Menerapkan rasio dan resolusi video dari pengaturan. */
fun LifecycleCameraController.applySettings(s: Settings) {
    val selector = ResolutionSelector.Builder().setAspectRatioStrategy(
        if (s.wide) AspectRatioStrategy.RATIO_16_9_FALLBACK_AUTO_STRATEGY
        else AspectRatioStrategy.RATIO_4_3_FALLBACK_AUTO_STRATEGY).build()
    previewResolutionSelector = selector
    imageCaptureResolutionSelector = selector
    videoCaptureQualitySelector = QualitySelector.from(if (s.uhd) Quality.UHD else Quality.FHD,
        FallbackStrategy.lowerQualityOrHigherThan(Quality.FHD))
}

fun LifecycleCameraController.supports4k(): Boolean = cameraInfo?.let {
    Quality.UHD in Recorder.getVideoCapabilities(it).getSupportedQualities(androidx.camera.core.DynamicRange.SDR)
} ?: false
