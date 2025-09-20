package com.ktaskapi.application.service

import com.ktaskapi.application.dto.CreateTaskRequest
import com.ktaskapi.application.dto.UpdateTaskRequest
import com.ktaskapi.application.exception.TaskNotFoundException
import com.ktaskapi.domain.entities.TaskEntity
import com.ktaskapi.infrastructure.repository.TaskRepository
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class TaskService(private val taskRepository: TaskRepository) {

    @Transactional
    fun createdTask(taskRequest: CreateTaskRequest): TaskEntity {
        return try {
            val task = TaskEntity(
                title = taskRequest.title,
                description = taskRequest.description
            )
            taskRepository.save(task)
        } catch (ex: Exception) {
            throw RuntimeException("Erro ao criar task: ${ex.message}", ex)

        }
    }

    fun getTaskById(id: UUID): TaskEntity {
        return taskRepository.findById(id).orElseThrow { TaskNotFoundException(id) }
    }

    fun getAllTask(): List<TaskEntity> {
        return taskRepository.findAll()
    }

    @Transactional
    fun deleteTask(id: UUID) {
        if(!taskRepository.existsById(id)){
            throw TaskNotFoundException(id)
        }
        taskRepository.deleteById(id)
    }

    @Transactional
    fun updateTask(id: UUID ,updateRequest: UpdateTaskRequest): TaskEntity{
        val existsTasks = getTaskById(id)
        val updatedTasks = existsTasks.copy(
            title = updateRequest.title?:existsTasks.title,
            description = updateRequest.description?:existsTasks.description
        )
        return taskRepository.save(updatedTasks)
    }
}