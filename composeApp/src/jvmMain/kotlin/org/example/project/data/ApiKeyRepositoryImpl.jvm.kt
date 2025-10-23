package org.example.project.data

import org.example.project.util.SettingsManager

actual fun createSettingsManager(): SettingsManager {
    return SettingsManager()
}
