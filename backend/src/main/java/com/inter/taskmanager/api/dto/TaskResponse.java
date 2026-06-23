package com.inter.taskmanager.api.dto;

import java.time.LocalDateTime;

import com.inter.taskmanager.domain.model.TaskStatus;

public record TaskResponse(

        Long id,

        String title,

        String description,

        TaskStatus status,

        LocalDateTime createdAt

) {}