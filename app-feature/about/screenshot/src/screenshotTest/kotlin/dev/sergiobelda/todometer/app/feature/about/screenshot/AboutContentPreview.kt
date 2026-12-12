package dev.sergiobelda.todometer.app.feature.about.screenshot

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.PreviewWrapper
import com.android.tools.screenshot.PreviewTest
import dev.sergiobelda.fonament.presentation.ui.NoContentState
import dev.sergiobelda.todometer.app.common.ui.tooling.preview.PreviewLandscape
import dev.sergiobelda.todometer.app.common.ui.tooling.preview.PreviewLightDark
import dev.sergiobelda.todometer.app.common.ui.tooling.preview.PreviewLocales
import dev.sergiobelda.todometer.app.common.ui.tooling.preview.TodometerAppPreviewWrapper
import dev.sergiobelda.todometer.app.feature.about.ui.AboutContent
import dev.sergiobelda.todometer.app.feature.about.ui.AboutUIState

@PreviewTest
@PreviewLocales
@PreviewLightDark
@PreviewLandscape
@PreviewWrapper(TodometerAppPreviewWrapper::class)
@Composable
fun AboutContentPreview() {
    AboutContent(
        uiState = AboutUIState,
        contentState = NoContentState,
    )
}
