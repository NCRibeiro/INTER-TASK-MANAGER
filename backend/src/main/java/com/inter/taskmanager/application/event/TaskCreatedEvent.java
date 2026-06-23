package com.inter.taskmanager.application.event;

public record TaskCreatedEvent(
        Long taskId,
        String title
) {
}