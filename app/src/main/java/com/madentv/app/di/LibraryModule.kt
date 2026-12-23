package com.madentv.app.di

import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import com.madentv.app.ui.screens.library.DetailViewModel
import com.madentv.app.ui.screens.library.LibraryViewModel
import com.madentv.app.ui.screens.library.VodTuner

/**
 * Movies and Series, and the tuner they share.
 *
 * A `single` for the same reason the live tuner is one: the film is what is playing, and it outlives
 * the list it was started from.
 */
val libraryModule = module {
    single {
        VodTuner(
            context = androidContext(),
            movieDao = get(),
            seriesDao = get(),
            categoryDao = get(),
            profileDao = get(),
            sourceDao = get(),
            historyDao = get(),
            progressDao = get(),
            settings = get(),
            streamUrlResolver = get(),
            externalPlayerLauncher = get(),
            subtitleController = get(),
            metadata = get(),
            session = get(),
            liveTuner = get(),
            dataSaver = get(),
            cast = get(),
            player = get(),
            watchSession = get(),
            customize = get(),
            skip = get(),
            downloadPlayback = get(),
        )
    }
    viewModelOf(::LibraryViewModel)
    viewModelOf(::DetailViewModel)
}
