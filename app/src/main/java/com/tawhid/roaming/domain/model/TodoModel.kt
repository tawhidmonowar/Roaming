package com.tawhid.roaming.domain.model

import java.util.Date

data class TodoModel(
    val id: Int,
    val title: String,
    val createdAt: Date
)