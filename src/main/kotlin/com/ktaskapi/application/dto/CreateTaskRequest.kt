package com.ktaskapi.application.dto
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class CreateTaskRequest(
    @field:NotBlank(message = "O título não pode estar em branco.")
    @field:Size(min = 3, max = 100, message = "O título deve ter entre 3 e 100 caracteres.")
    val title: String,
    val description: String?
)

