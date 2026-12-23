package com.madentv.app.ui.screens

import androidx.compose.runtime.Composable
import com.madentv.app.ui.screens.library.LibraryTab
import com.madentv.app.ui.screens.settings.AboutPage
import com.madentv.app.ui.screens.settings.SettingsBackupPage
import com.madentv.app.ui.screens.settings.SettingsErrorLogPage
import com.madentv.app.ui.screens.settings.SettingsLocalSyncPage

/**
 * One More page, chosen by its route — the same shape `SettingsGroupPage` has, and for the same
 * reason: a page is wired once, so it can never be reachable by a route and missing from it.
 *
 * Five of the eight are pages that already existed and only changed door. Favourites, Watch
 * history and Recordings are the ones that are genuinely new.
 */
@Composable
fun MoreLeafPage(
    leaf: MoreLeaf,
    onOpenChannel: (channelId: Long, openCatchup: Boolean) -> Unit,
    onOpenItem: (LibraryTab, Long) -> Unit,
    onOpenPlayer: () -> Unit,
    onOpenLanguage: () -> Unit,
) {
    when (leaf) {
        MoreLeaf.FAVORITES -> FavoritesScreen(onOpenChannel, onOpenItem)
        MoreLeaf.HISTORY -> WatchHistoryScreen(onOpenChannel, onOpenItem, onOpenPlayer)
        MoreLeaf.BACKUP -> SettingsBackupPage()
        MoreLeaf.LOCAL_SYNC -> SettingsLocalSyncPage()
        MoreLeaf.ERROR_LOG -> SettingsErrorLogPage()
        MoreLeaf.ABOUT -> AboutPage(onOpenLanguage)
    }
}
