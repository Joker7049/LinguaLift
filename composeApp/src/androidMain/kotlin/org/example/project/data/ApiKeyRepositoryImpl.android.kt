package org.example.project.data

import android.content.Context
import org.example.project.util.SettingsManager

actual fun createSettingsManager(): SettingsManager {
    return SettingsManager(ContextProvider.context)
}

object ContextProvider {
    lateinit var context: Context
}
