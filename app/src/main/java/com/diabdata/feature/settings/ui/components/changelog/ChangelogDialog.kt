package com.diabdata.feature.settings.ui.components.changelog

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.diabdata.core.utils.ui.SvgIcon
import com.diabdata.shared.R as shared

@Composable
fun ChangelogDialog(onDismiss: () -> Unit) {
    rememberScrollState()
    val confirmButtonText = stringResource(shared.string.common_close)
    val windowInfo = LocalWindowInfo.current
    val density = LocalDensity.current
    val maxHeight = with(density) { windowInfo.containerSize.height.toDp() * 0.45f }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.scrim.copy(alpha = 0.6f))
            .pointerInput(Unit) {
                detectTapGestures(onTap = { onDismiss() })
            },
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = MaterialTheme.shapes.extraLarge,
            tonalElevation = 6.dp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .clickable(
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() },
                    onClick = { }
                )
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    SvgIcon(
                        resId = shared.drawable.breaking_new_icon_vector,
                        modifier = Modifier.size(32.dp),
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = "Updates - 30/11/2026",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = maxHeight)
                ) {
                    changelogSection(
                        "\uD83D\uDCDC Open-Source Licenses",
                        listOf(
                            "New About screen (Settings → About): with the app version and an Open-source licenses list, generated at build time by AboutLibraries, so new dependencies show up automatically.",
                            "Full license texts now open in an in-app dialog, in a monospace font for readability, instead of an external link.",
                        )
                    )

                    changelogSection(
                        "\uD83D\uDD04 Backup Import",
                        listOf(
                            "Re-importing a backup no longer fails with a UNIQUE constraint error: each entry now carries a unique ID, and conflicts are resolved inside a single transaction, keeping the most recent version.",
                        )
                    )

                    changelogSection(
                        "\uD83D\uDDC4\uFE0F Database",
                        listOf(
                            "Fixed a crash when upgrading from database schema 21 (`MIGRATION_21_22`).",
                            "Entry timestamps migrated to `Instant`, and `updatedAt` is now kept in sync on every update"
                        )
                    )

                    changelogSection(
                        "\uD83D\uDC1B Bug Fixes",
                        listOf(
                            "Fixed recycling a medical device updating the wrong property.",
                            "Date pickers now follow the app's locale",
                            "Fixed the \"0 days\" label and missing French translations for empty quantities"
                        )
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    horizontalArrangement = Arrangement.End,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    TextButton(onClick = onDismiss) {
                        Text(confirmButtonText, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
    }
}
