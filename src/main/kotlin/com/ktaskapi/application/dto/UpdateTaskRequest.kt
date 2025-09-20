package com.ktaskapi.application.dto

data class UpdateTaskRequest(
    val title: String? = null,
    val description: String? = null
)