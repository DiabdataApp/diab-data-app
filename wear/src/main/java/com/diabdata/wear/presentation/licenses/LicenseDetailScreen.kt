package com.diabdata.wear.presentation.licenses

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.LayoutDirection
import androidx.wear.compose.foundation.lazy.TransformingLazyColumn
import androidx.wear.compose.foundation.lazy.rememberTransformingLazyColumnState
import androidx.wear.compose.material3.ListHeader
import androidx.wear.compose.material3.MaterialTheme
import androidx.wear.compose.material3.ScreenScaffold
import androidx.wear.compose.material3.Text
import androidx.wear.compose.material3.lazy.rememberTransformationSpec
import androidx.wear.compose.material3.lazy.transformedHeight
import com.diabdata.wear.R
import com.mikepenz.aboutlibraries.Libs
import com.mikepenz.aboutlibraries.util.withJson

@Composable
fun LicenseDetailScreen(libraryId: String?) {
    val transformationSpec = rememberTransformationSpec()
    val transformingLazyColumnState = rememberTransformingLazyColumnState()

    val context = LocalContext.current
    val libs = remember { Libs.Builder().withJson(context, R.raw.aboutlibraries).build() }

    val library = remember(libraryId) {
        libs.libraries.find { library ->
            library.uniqueId == libraryId
        }
    } ?: return

    val licenseNotFoundText = stringResource(R.string.licenses_not_found)

    ScreenScaffold(
        modifier = Modifier.fillMaxSize(),
        scrollState = transformingLazyColumnState
    ) { contentPadding ->
        TransformingLazyColumn(
            state = transformingLazyColumnState,
            contentPadding = contentPadding
        ) {
            item {
                ListHeader(
                    modifier = Modifier
                        .transformedHeight(this, transformationSpec)
                ) {
                    Text(
                        library.name
                    )
                }
            }
            item {
                Text(
                    modifier = Modifier
                        .padding(
                            horizontal = contentPadding
                                .calculateLeftPadding(LayoutDirection.Ltr),
                            vertical = contentPadding.calculateBottomPadding()
                        )
                        .transformedHeight(this, transformationSpec),
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontFamily = FontFamily.Monospace
                    ),
                    text = library.licenses.firstOrNull()?.licenseContent ?: licenseNotFoundText
                )
            }
        }
    }
}
