package com.personal.billarista.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.common.MimeTypes
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView

@Composable
fun VideoPlayer(modifier: Modifier = Modifier, url: String) {
    val context = LocalContext.current
    // Crear una instancia de ExoPlayer
    val exoPlayer = remember {
        ExoPlayer.Builder(context)
            .build()
            .apply {
                // Configurar la URL RTSP
                val mediaItem = MediaItem.Builder()
                    .setUri(url)
                    .setMimeType(MimeTypes.APPLICATION_RTSP)
                    .build()
                setMediaItem(mediaItem)
                prepare()
                playWhenReady = true
            }
    }
    // Liberar el ExoPlayer cuando ya no se necesite
    AndroidView(modifier = modifier, factory = { PlayerView(context).apply { player = exoPlayer } })
    DisposableEffect(
        Unit
    ) {
        onDispose {
            exoPlayer.setVideoSurface(null)
            exoPlayer.release()
        }
    }
}
