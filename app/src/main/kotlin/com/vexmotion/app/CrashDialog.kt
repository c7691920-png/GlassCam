package com.vexmotion.app

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp

/** Ditampilkan saat aplikasi dibuka setelah berhenti tiba-tiba: tawarkan membagikan laporan atau menghapusnya. */
@Composable
fun CrashDialog(report: String, onShare: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Aplikasi berhenti tiba-tiba") },
        text = {
            Column {
                Text("Terakhir kali VEXMOTION berhenti karena galat. Bagikan laporan ini ke pengembang untuk membantu memperbaikinya. Tidak ada yang dikirim otomatis.",
                    style = MaterialTheme.typography.bodySmall)
                Text(
                    report,
                    Modifier.padding(top = 8.dp).heightIn(max = 220.dp).verticalScroll(rememberScrollState()),
                    style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace),
                )
            }
        },
        confirmButton = { TextButton(onClick = onShare) { Text("Bagikan") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Hapus") } },
    )
}

fun shareCrashReport(context: Context, report: String) {
    val send = Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_SUBJECT, "Laporan crash VEXMOTION").putExtra(Intent.EXTRA_TEXT, report)
    runCatching { context.startActivity(Intent.createChooser(send, "Bagikan laporan")) }
}
