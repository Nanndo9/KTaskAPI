package com.ktaskapi.application.controller

import com.ktaskapi.application.dto.CreateTaskRequest
import com.ktaskapi.application.dto.TaskResponse
import com.ktaskapi.application.service.TaskService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/task")
class TaskController(private  val taskService: TaskService) {

    @PostMapping
    fun createTask(@RequestBody createTaskRequest: CreateTaskRequest): ResponseEntity<TaskResponse> {
        val task = taskService.createdTask(createTaskRequest)
        val response = TaskResponse(
            id = task.id,
            title = task.title,
            description = task.description,
            status = task.status,
            createdAt = task.createdAt,
            updatedAt = task.updatedAt
        )
        return ResponseEntity.status(HttpStatus.CREATED).body(response)
    }

    @GetMapping("/{id}")
    fun getTaskById(@PathVariable id: UUID):ResponseEntity<TaskResponse>{
        val task = taskService.getTaskById(id)
        val response = TaskResponse(
            id = task.id,
            title = task.title,
            description = task.description,
            status = task.status,
            createdAt = task.createdAt,
            updatedAt = task.updatedAt
        )
        return ResponseEntity.ok(response)
    }
    @GetMapping
    fun getAllTasks():ResponseEntity<List<TaskResponse>>{
        val task = taskService.getAllTask()
        val response = task.map { task ->
            TaskResponse(
                id = task.id,
                title = task.title,
                description = task.description,
                status = task.status,
                createdAt = task.createdAt,
                updatedAt = task.updatedAt
            )
        }

        return ResponseEntity.ok(response)
    }

}