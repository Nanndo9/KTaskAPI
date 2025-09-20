package com.ktaskapi.application.dto

import com.ktaskapi.domain.enums.TaskStatus
import java.time.LocalDateTime
import java.util.UUID

data class TaskResponse(
    val id: UUID,
    val title: String,
    val description: String?,
    val status: TaskStatus,
    val createdAt: LocalDateTime?,
    val updatedAt: LocalDateTime?
)
