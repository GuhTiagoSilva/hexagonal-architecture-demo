package com.demo.hexagonal_architecture_demo.repositories;

import com.demo.hexagonal_architecture_demo.entities.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TaskRepository extends JpaRepository<TaskEntity, UUID> {
}
