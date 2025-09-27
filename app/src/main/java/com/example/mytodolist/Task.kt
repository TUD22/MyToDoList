package com.example.mytodolist

import java.util.Date

data class Task(
    var id: Int,
    var name: String,
    var priority: Int,
    var status: String,
    var details: String,
    var date: Date
)
