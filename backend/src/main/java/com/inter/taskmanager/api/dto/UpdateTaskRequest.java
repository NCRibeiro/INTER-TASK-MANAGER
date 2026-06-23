package com.inter.taskmanager.api.dto;

import com.inter.taskmanager.domain.model.TaskStatus;

public record UpdateTaskRequest(

        String title,

        String description,

        TaskStatus status

) {
}