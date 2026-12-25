package com.example.android2ndcourse.fourth_task.model

import java.time.LocalDate

data class Book (
    val id: Int,
    val name: String,
    val date: LocalDate
)

fun dateToString(date: LocalDate): String {
    val day = date.dayOfMonth.toString().padStart(2, '0')
    val month = date.monthValue.toString().padStart(2, '0')

    return "$day.$month.${date.year}"
}
