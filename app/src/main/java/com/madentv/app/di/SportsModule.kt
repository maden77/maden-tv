package com.madentv.app.di

import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import com.madentv.app.ui.screens.sports.SportsPlayback
import com.madentv.app.ui.screens.sports.SportsSettingsViewModel
import com.madentv.app.ui.screens.sports.SportsViewModel

/** Sports Hub: the screens' view-models and what the player knows about a match. Lazy; nothing runs at launch. */
val sportsModule = module {
    singleOf(::SportsPlayback)
    viewModel { SportsViewModel(get(), get(), get(), get(), get(), get(), get(), get(), get(), get()) }
    viewModel { SportsSettingsViewModel(get(), get(), get(), get(), get(), get(), get()) }
}
