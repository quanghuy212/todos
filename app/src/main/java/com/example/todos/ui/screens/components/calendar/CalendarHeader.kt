package com.example.todos.ui.screens.components.calendar

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.todos.ui.theme.ToDosTheme
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalendarHeader(
    month: LocalDate,
    onPreviousMonthClick: () -> Unit,
    onNextMonthClick: () -> Unit
) {

    val monthStringFormatted = month
        .format(DateTimeFormatter.ofPattern("MMMM - yyyy", Locale("vi", "VN"))).replaceFirstChar { it.uppercase() }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Previous Month
        IconButton(
            onClick = onPreviousMonthClick
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack,"Button on click previous month")
        }

        Text(
            text = monthStringFormatted,
            style = MaterialTheme.typography.titleLarge
        )

        // Next Month
        IconButton(
            onClick = onNextMonthClick
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowForward,"Button on click next month")
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true)
@Composable
fun CalendarHeaderPreview() {
    ToDosTheme {
        CalendarHeader(
            month = LocalDate.now(),
            onNextMonthClick = {},
            onPreviousMonthClick = {}
        )
    }
}