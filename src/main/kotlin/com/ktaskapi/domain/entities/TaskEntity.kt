package com.ktaskapi.domain.entities

import com.ktaskapi.domain.enums.TaskStatus
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.Id
import org.springframework.context.annotation.Description
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedDate
import java.time.LocalDateTime
import java.util.UUID

@Entity
data class TaskEntity (
    @Id
    val id: UUID = UUID.randomUUID(),

    var title: String,

    var description: String?,

    @Enumerated(EnumType.STRING)
    var status: TaskStatus = TaskStatus.INCOMPLETE,

    @Column(nullable = false, updatable = false)
    var createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(nullable = true)
    var updatedAt: LocalDateTime? = null
)