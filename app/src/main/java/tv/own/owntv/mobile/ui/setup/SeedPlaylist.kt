package tv.own.owntv.mobile.ui.setup

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

/**
 * The free public playlist shipped inside the APK, so a first install already has channels to look
 * at instead of an empty Live TV list. The wizard imports it exactly like a file the user picked:
 * the bytes land in `filesDir` (a source keeps pointing at a local file after a reboot), then the
 * same [SetupViewModel.startM3u] path parses and syncs it.
 *
 * These are publicly listed free-to-air / community streams; the import adds the catalogue only —
 * a paid provider account still has to be added by hand.
 */
private const val SEED_ASSET = "seed/free-indonesia.m3u"
private const val PLAYLIST_DIR = "playlists"
private const val SEED_FILE_NAME = "free-indonesia.m3u"

/** Copies the bundled playlist into the app's playlist folder; null if the asset could not be read. */
suspend fun copySeedPlaylist(context: Context): File? = withContext(Dispatchers.IO) {
    runCatching {
        val dir = File(context.filesDir, PLAYLIST_DIR).apply { mkdirs() }
        val target = dir.resolve(SEED_FILE_NAME)
        context.assets.open(SEED_ASSET).use { input ->
            target.outputStream().use { output -> input.copyTo(output) }
        }
        target.takeIf { it.length() > 0 }
    }.getOrNull()
}
