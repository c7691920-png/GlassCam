package com.glasscam.app

import android.content.SharedPreferences
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp

fun albumNames(prefs: SharedPreferences) = prefs.getStringSet("albums", emptySet())!!.sorted()
fun albumItems(prefs: SharedPreferences, name: String) = prefs.getStringSet("album:$name", emptySet())!!.toSet()

@Composable
fun AlbumDialog(prefs: SharedPreferences, key: String, onClose: () -> Unit) {
    var name by remember { mutableStateOf("") }
    fun add(album: String) {
        prefs.edit()
            .putStringSet("albums", albumNames(prefs).toSet() + album)
            .putStringSet("album:$album", albumItems(prefs, album) + key)
            .apply()
        onClose()
    }
    AlertDialog(
        onDismissRequest = onClose,
        title = { Text("Tambah ke Album") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                albumNames(prefs).forEach { album -> TextButton({ add(album) }) { Text(album) } }
                OutlinedTextField(name, { name = it.take(24) }, label = { Text("Album baru") }, singleLine = true)
            }
        },
        confirmButton = { TextButton({ if (name.isNotBlank()) add(name.trim()) }) { Text("Simpan") } },
        dismissButton = { TextButton(onClose) { Text("Batal") } }
    )
}
