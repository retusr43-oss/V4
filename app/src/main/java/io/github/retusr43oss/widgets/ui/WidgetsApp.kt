package io.github.retusr43oss.widgets.ui

import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.core.os.LocaleListCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import io.github.retusr43oss.widgets.settings.AppLanguage
import io.github.retusr43oss.widgets.settings.SettingsState
import io.github.retusr43oss.widgets.settings.SettingsViewModel
import io.github.retusr43oss.widgets.ui.settings.SettingsScreen
import io.github.retusr43oss.widgets.ui.theme.WidgetsTheme

@Composable
fun WidgetsApp(viewModel: SettingsViewModel) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    when (val current = state) {
        SettingsState.Loading -> LoadingGate()
        is SettingsState.Ready -> {
            var language by remember { mutableStateOf(currentLanguage()) }
            WidgetsTheme(current.settings) {
                SettingsScreen(
                    settings = current.settings,
                    language = language,
                    onThemeMode = viewModel::setThemeMode,
                    onPalette = viewModel::setPalette,
                    onLanguage = {
                        language = it
                        applyLanguage(it)
                    },
                )
            }
        }
    }
}

private fun currentLanguage(): AppLanguage =
    AppLanguage.fromTag(AppCompatDelegate.getApplicationLocales().toLanguageTags())

private fun applyLanguage(language: AppLanguage) {
    // AppCompat stores the choice itself and recreates the activity, so no data is touched.
    val locales = if (language == AppLanguage.SYSTEM) {
        LocaleListCompat.getEmptyLocaleList()
    } else {
        LocaleListCompat.forLanguageTags(language.tag)
    }
    AppCompatDelegate.setApplicationLocales(locales)
}
