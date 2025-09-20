package com.ktaskapi.application.exception

import java.util.UUID

class TaskNotFoundException(id: UUID) : RuntimeException("Task não encontrada com id: $id")