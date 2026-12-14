package com.jel.taskflow.core.utils

import android.text.format.DateUtils
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import java.util.Locale
import kotlin.time.Instant

/**
 * The first locale of the user. Read from the configuration, so the composable recomposes when the
 * user changes the device language (Locale.getDefault() does not).
 */
val currentLocale: Locale
    @Composable
    @ReadOnlyComposable
    get() = LocalConfiguration.current.locales[0]

fun Instant.toRelativeTime(): String =
    DateUtils.getRelativeTimeSpanString(
        this.toEpochMilliseconds(),
        System.currentTimeMillis(),
        DateUtils.MINUTE_IN_MILLIS,
        DateUtils.FORMAT_ABBREV_RELATIVE
    ).toString()

fun Instant.toRelativeDay(): String =
    DateUtils.getRelativeTimeSpanString(
        this.toEpochMilliseconds(),
        System.currentTimeMillis(),
        DateUtils.DAY_IN_MILLIS,
        DateUtils.FORMAT_SHOW_DATE or DateUtils.FORMAT_ABBREV_RELATIVE
    ).toString()

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarDefaults.flatColors(
    containerColor: Color = MaterialTheme.colorScheme.background,
    contentColor: Color = MaterialTheme.colorScheme.onBackground
): TopAppBarColors {
    return topAppBarColors(
        containerColor = containerColor,
        scrolledContainerColor = containerColor,
        navigationIconContentColor = contentColor,
        titleContentColor = contentColor,
        actionIconContentColor = contentColor
    )
}