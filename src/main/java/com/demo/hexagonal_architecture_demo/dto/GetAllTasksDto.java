package com.demo.hexagonal_architecture_demo.dto;

import java.util.UUID;

public record GetAllTasksDto(UUID id, String title, String description) {
}
