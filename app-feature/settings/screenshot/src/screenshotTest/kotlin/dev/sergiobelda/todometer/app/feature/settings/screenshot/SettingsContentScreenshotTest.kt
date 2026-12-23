/*
 * Copyright 2025 Sergio Belda
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package dev.sergiobelda.todometer.app.feature.settings.screenshot

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewWrapper
import androidx.compose.ui.tooling.preview.datasource.CollectionPreviewParameterProvider
import com.android.tools.screenshot.PreviewTest
import dev.sergiobelda.fonament.presentation.ui.NoContentState
import dev.sergiobelda.todometer.app.common.ui.tooling.preview.PreviewLandscape
import dev.sergiobelda.todometer.app.common.ui.tooling.preview.PreviewLightDark
import dev.sergiobelda.todometer.app.common.ui.tooling.preview.PreviewLocales
import dev.sergiobelda.todometer.app.common.ui.tooling.preview.TodometerAppPreviewWrapper
import dev.sergiobelda.todometer.app.feature.settings.ui.SettingsContent
import dev.sergiobelda.todometer.app.feature.settings.ui.SettingsUIState
import dev.sergiobelda.todometer.common.domain.preference.AppTheme

class SettingsContentScreenshotTest {
    @PreviewTest
    @PreviewLocales
    @PreviewLightDark
    @PreviewLandscape
    @Composable
    @PreviewWrapper(TodometerAppPreviewWrapper::class)
    fun SettingsContentPreview() {
        SettingsContent(
            uiState = SettingsUIState(),
            contentState = NoContentState,
        )
    }

    @PreviewTest
    @Preview
    @Composable
    @PreviewWrapper(TodometerAppPreviewWrapper::class)
    fun SettingsContentSelectionPreview(
        @PreviewParameter(AppThemeProvider::class) appTheme: AppTheme,
    ) {
        SettingsContent(
            uiState =
                SettingsUIState(
                    appTheme = appTheme,
                ),
            contentState = NoContentState,
        )
    }
}

class AppThemeProvider : CollectionPreviewParameterProvider<AppTheme>(AppTheme.entries)
