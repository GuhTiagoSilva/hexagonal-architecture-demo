package com.demo.hexagonal_architecture_demo.controllers;

import com.demo.hexagonal_architecture_demo.dto.CreateTaskDto;
import com.demo.hexagonal_architecture_demo.dto.CreateTaskResponseDto;
import com.demo.hexagonal_architecture_demo.dto.GetAllTasksDto;
import com.demo.hexagonal_architecture_demo.dto.GetTaskByIdDto;
import com.demo.hexagonal_architecture_demo.services.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping()
    @ResponseStatus(HttpStatus.OK)
    public List<GetAllTasksDto> findAll() {
        return taskService.getAllTasks();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreateTaskResponseDto createTask(@RequestBody CreateTaskDto createTaskDto) {
        return taskService.createTask(createTaskDto);
    }

    @GetMapping(value = "{id}")
    @ResponseStatus(HttpStatus.OK)
    public GetTaskByIdDto getTaskById(@PathVariable UUID id) {
        return taskService.getTaskById(id);
    }
}
