package com.glasscam.app

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen(s: Settings, has4k: Boolean, change: (Settings) -> Unit, close: () -> Unit) {
    Column(Modifier.padding(24.dp).glass(RoundedCornerShape(28.dp)).padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        GlassChip("Grid: ${if (s.grid) "aktif" else "mati"}") { change(s.copy(grid = !s.grid)) }
        GlassChip("Timer: ${s.timer} detik") { change(s.copy(timer = when (s.timer) { 0 -> 3; 3 -> 10; else -> 0 })) }
        GlassChip("Rasio: ${if (s.wide) "16:9" else "4:3"}") { change(s.copy(wide = !s.wide)) }
        GlassChip(if (!has4k) "4K tidak didukung" else "Video: ${if (s.uhd) "4K" else "1080p"}") { if (has4k) change(s.copy(uhd = !s.uhd)) }
        GlassChip("Filter foto: ${PhotoFilter.entries[s.filter].title}") { change(s.copy(filter = (s.filter + 1) % PhotoFilter.entries.size)) }
        GlassChip("Watermark: ${if (s.mark) "aktif" else "mati"}") { change(s.copy(mark = !s.mark)) }
        GlassChip("Tutup", onClick = close)
    }
}
