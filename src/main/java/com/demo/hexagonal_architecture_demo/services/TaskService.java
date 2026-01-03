package com.demo.hexagonal_architecture_demo.services;

import com.demo.hexagonal_architecture_demo.dto.CreateTaskDto;
import com.demo.hexagonal_architecture_demo.dto.CreateTaskResponseDto;
import com.demo.hexagonal_architecture_demo.dto.GetAllTasksDto;
import com.demo.hexagonal_architecture_demo.dto.GetTaskByIdDto;
import com.demo.hexagonal_architecture_demo.entities.TaskEntity;
import com.demo.hexagonal_architecture_demo.repositories.TaskRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.ResourceAccessException;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Transactional(readOnly = true)
    public GetTaskByIdDto getTaskById(UUID id) {
        TaskEntity task = taskRepository
                .findById(id)
                .orElseThrow(
                        () -> new ResourceAccessException("Task with id: ".concat(id.toString()).concat(" not found"))
                );
        return new GetTaskByIdDto(task.getTitle(), task.getDescription());
    }

    @Transactional(readOnly = true)
    public List<GetAllTasksDto> getAllTasks() {
        return taskRepository
                .findAll()
                .stream()
                .map(
                        taskEntity -> new GetAllTasksDto(taskEntity.getId(), taskEntity.getTitle(), taskEntity.getDescription()))
                .toList();
    }

    public CreateTaskResponseDto createTask(CreateTaskDto createTaskDto) {
        TaskEntity task = new TaskEntity();
        task.setTitle(createTaskDto.title());
        task.setDescription(createTaskDto.description());
        task = taskRepository.save(task);
        return new CreateTaskResponseDto(task.getId(), task.getTitle(), task.getDescription(), Instant.now());
    }

}
