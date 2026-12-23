package com.madentv.app

import android.content.Context
import tv.own.owntv.core.i18n.LocaleStore

/**
 * First-launch locale decision for this fork.
 *
 * Upstream defaults to the system locale when nothing is persisted (`""`). On a fresh install this
 * app defaults to Bahasa Indonesia instead; the moment the user chooses anything in the language
 * picker — including the explicit "System default" row, which persists an empty tag — the persisted
 * selection wins and this helper stops substituting.
 *
 * The preferences file and key are core's private contract (`owntv_locale` / `ui_language`, read by
 * [LocaleStore]); reading `contains` here only distinguishes "never chosen" from "deliberately
 * reset to system", it never writes anything.
 */
object LocaleBoot {
    private const val PREFS_NAME = "owntv_locale"
    private const val KEY_UI_LANGUAGE = "ui_language"

    /** BCP-47 tag used on a fresh install before any user choice. */
    const val FIRST_RUN_TAG = "id"

    /** Tag to apply at startup: [FIRST_RUN_TAG] when no preference exists, otherwise the stored tag. */
    fun effectiveTag(context: Context): String {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        if (!prefs.contains(KEY_UI_LANGUAGE)) return FIRST_RUN_TAG
        return LocaleStore.from(context).readBlocking()
    }
}
