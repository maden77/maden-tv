package com.madentv.app.di

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import org.koin.android.ext.koin.androidApplication
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import tv.own.owntv.core.categorylock.CategoryRelock
import com.madentv.app.ui.categorylock.CategoryLockViewModel
import com.madentv.app.ui.categorylock.SettingsPinViewModel
import com.madentv.app.ui.profiles.ProfileGateSession
import com.madentv.app.ui.profiles.ProfilesViewModel
import com.madentv.app.ui.screens.ContentActions
import com.madentv.app.ui.screens.settings.BackupViewModel
import com.madentv.app.ui.setup.SetupViewModel
import com.madentv.app.ui.shell.ShellViewModel
import com.madentv.app.ui.shell.StartupLiveSelection

/** The app shell's own bindings. `NavVisibility` and `SourceImporter` come from core's `dataModule`. */
val shellModule = module {
    // Shared by every screen with a long-press menu, so it is bound where nothing owns it.
    singleOf(::ContentActions)
    // Set by the shell on launch, taken by Live TV when it opens — neither owns the other.
    singleOf(::StartupLiveSelection)
    viewModelOf(::ShellViewModel)
    // Category locks: each browse screen's PIN prompts, and the app-wide relock on leaving the app or
    // changing profile. On the main thread, because what it seals it stops in the players.
    viewModelOf(::CategoryLockViewModel)
    viewModelOf(::SettingsPinViewModel)
    // One Settings PIN visit for the whole app: the guarded pages are routes of their own.
    single { com.madentv.app.ui.categorylock.SettingsPinSession() }
    single { com.madentv.app.ui.categorylock.MenuChangeGate(get()) }
    single { CategoryRelock(CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate), get(), get(), get()) }
    single { com.madentv.app.ui.categorylock.SealedPlaybackHost() }
    viewModel { ProfilesViewModel(get(), get(), get(), androidApplication(), get()) }
    viewModelOf(::ProfileGateSession)
    // The counts the More rows and the Favourites / History chips carry.
    viewModel {
        com.madentv.app.ui.screens.MoreCountsViewModel(get(), get(), get(), get(), get(), get(), get(), get(), get(), get(), get(), get(), get())
    }
    viewModel { BackupViewModel(get(), androidApplication(), get(), get(), get(), get()) }
    viewModel { com.madentv.app.ui.screens.settings.LocalSyncViewModel(get(), get(), get()) }
    // The agreements, the sync manager, the runner's results, the listener and the profiles it may
    // share. The device is not a dependency: the sheet is handed the one it edits.
    viewModel { com.madentv.app.ui.screens.settings.LocalAutoSyncViewModel(get(), get(), get(), get(), get(), get()) }
    // An import has to outlive the wizard screen that started it — "Run in background" is exactly
    // that promise — so it runs here rather than in a ViewModel that dies with its navigation entry.
    single<CoroutineScope> { CoroutineScope(SupervisorJob() + Dispatchers.Default) }
    viewModel { SetupViewModel(get(), get(), get(), get(), androidApplication(), get(), get()) }
}
