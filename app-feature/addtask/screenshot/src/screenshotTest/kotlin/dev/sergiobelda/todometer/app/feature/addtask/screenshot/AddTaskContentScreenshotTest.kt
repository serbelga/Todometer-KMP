/*
 * Copyright 2026 Sergio Belda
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

package dev.sergiobelda.todometer.app.feature.addtask.screenshot

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.PreviewWrapper
import com.android.tools.screenshot.PreviewTest
import dev.sergiobelda.todometer.app.common.ui.tooling.preview.PreviewLandscape
import dev.sergiobelda.todometer.app.common.ui.tooling.preview.PreviewLightDark
import dev.sergiobelda.todometer.app.common.ui.tooling.preview.PreviewLocales
import dev.sergiobelda.todometer.app.common.ui.tooling.preview.TodometerAppPreviewWrapper
import dev.sergiobelda.todometer.app.feature.addtask.ui.AddTaskContent
import dev.sergiobelda.todometer.app.feature.addtask.ui.AddTaskUIState
import dev.sergiobelda.todometer.app.feature.addtask.ui.rememberAddTaskContentState

class AddTaskContentScreenshotTest {
    @OptIn(ExperimentalMaterial3Api::class)
    @PreviewTest
    @PreviewLocales
    @PreviewLightDark
    @PreviewLandscape
    @Composable
    @PreviewWrapper(TodometerAppPreviewWrapper::class)
    fun AddTaskContentPreview() {
        AddTaskContent(
            uiState = AddTaskUIState(),
            contentState = rememberAddTaskContentState(),
        )
    }
}
