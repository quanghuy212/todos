package com.example.todos.ui.screens.components.calendar

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.todos.ui.theme.ToDosTheme
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalendarView() {
    // 1. Quản lý trạng thái tháng hiện tại
    val currentMonth = remember { mutableStateOf(LocalDate.now().withDayOfMonth(1)) }

    // 2. Quản lý trạng thái ngày đang được chọn
    val selectedDate = remember { mutableStateOf<LocalDate?>(LocalDate.now()) }

    // Logic chuyển tháng
    val nextMonth = { currentMonth.value = currentMonth.value.plusMonths(1) }
    val previousMonth = { currentMonth.value = currentMonth.value.minusMonths(1) }

    // Lấy danh sách các ngày để hiển thị
    val daysToDisplay = getDaysInMonth(currentMonth.value)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            //.background(Color.White)
            .padding(8.dp)
    ) {
        // Tiêu đề: Tháng và Nút điều hướng
        CalendarHeader(
            month = currentMonth.value,
            onPreviousMonthClick = previousMonth,
            onNextMonthClick = nextMonth
        )

        // Tiêu đề: Các ngày trong tuần (T2, T3, ...)
        DayOfWeekHeader()

        // Lưới ngày
        CalendarGrid(
            days = daysToDisplay,
            selectedDate = selectedDate.value,
            onDayClick = { date ->
                selectedDate.value = date
                //onDateSelected(date) // Gọi callback khi ngày được chọn
            }
        )

        Spacer(Modifier.height(16.dp))

        // Hiển thị ngày đã chọn (Ví dụ)
        Text(
            text = "Ngày đã chọn: ${selectedDate.value?.format(DateTimeFormatter.ISO_DATE) ?: "Chưa chọn"}",
            modifier = Modifier.padding(horizontal = 16.dp)
        )
    }
}

@RequiresApi(Build.VERSION_CODES.O)
fun getDaysInMonth(date: LocalDate): List<LocalDate?> {
    val days = mutableListOf<LocalDate?>()
    val firstDayOfMonth = date.withDayOfMonth(1)

    // Tính toán các ngày trống ở đầu (để căn chỉnh T2-CN)
    val dayOfWeek = firstDayOfMonth.dayOfWeek.value // 1 (Mon) to 7 (Sun)
    val startOffset = if (dayOfWeek == 7) 6 else dayOfWeek - 1 // 0 for Mon, 6 for Sun

    repeat(startOffset) { days.add(null) }

    // Thêm các ngày trong tháng
    for (i in 1..firstDayOfMonth.lengthOfMonth()) {
        days.add(firstDayOfMonth.withDayOfMonth(i))
    }

    return days
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true)
@Composable
fun CalendarViewPreview() {
    ToDosTheme {
        CalendarView()
    }
}


