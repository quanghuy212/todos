package com.example.todos.ui.screens.components.calendar

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DayItem(
    date: LocalDate?,
    isToday: Boolean,
    hasToDos: Boolean,
    isSelected: Boolean,
    onDayClick: (LocalDate) -> Unit
) {
    Box(
        modifier = Modifier.aspectRatio(1f)
            .clickable { },
        contentAlignment = Alignment.Center
    ) {
        if (date!=null) {
            Text(
                text = date.dayOfMonth.toString(),
            )

            if (hasToDos) {
                Spacer(modifier = Modifier.height(2.dp))
                Box(
                    modifier = Modifier
                        .size(4.dp)
                        .background(Color(0xFF3366FF), shape = CircleShape)
                )
            }
        }
    }
}