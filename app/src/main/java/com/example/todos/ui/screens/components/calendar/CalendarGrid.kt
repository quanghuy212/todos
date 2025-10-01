package com.example.todos.ui.screens.components.calendar

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalendarGrid(
    days: List<LocalDate?>,
    selectedDate: LocalDate?,
    onDayClick: (LocalDate) -> Unit
) {
    val today = LocalDate.now()

    // Lưới ngày (7 cột cho 7 ngày trong tuần)
    Column {
        days.chunked(7).forEach { week ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                week.forEach { date ->
                    val isSelected = date == selectedDate
                    val isToday = date == today

                    // Mỗi ô chiếm 1/7 chiều rộng
                    Box(modifier = Modifier.weight(1f)) {
                        DayItem(
                            date = date,
                            isSelected = isSelected,
                            onDayClick = onDayClick
                        )
                    }
                }

                // Bổ sung ô trống nếu tuần chưa đủ 7 ngày
                repeat(7 - week.size) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}