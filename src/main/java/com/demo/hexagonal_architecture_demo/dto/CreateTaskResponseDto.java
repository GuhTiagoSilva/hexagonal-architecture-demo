package com.demo.hexagonal_architecture_demo.dto;

import java.time.Instant;
import java.util.UUID;

public record CreateTaskResponseDto(UUID id, String title, String description, Instant createdAt) {
}
