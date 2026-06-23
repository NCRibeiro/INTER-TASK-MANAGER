package com.inter.taskmanager.application.service;

import java.time.LocalDateTime;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import com.inter.taskmanager.application.event.TaskCreatedEvent;
import com.inter.taskmanager.domain.model.Task;
import com.inter.taskmanager.domain.model.TaskStatus;
import com.inter.taskmanager.domain.repository.TaskRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class CreateTaskService {

    private final TaskRepository repository;

    private final ApplicationEventPublisher publisher;

    public Task create(
            String title,
            String description
    ) {

        Task task =
                Task.builder()
                        .title(title)
                        .description(description)
                        .status(TaskStatus.PENDING)
                        .createdAt(
                                LocalDateTime.now()
                        )
                        .build();

        Task saved =
                repository.save(task);

        publisher.publishEvent(
                new TaskCreatedEvent(
                        saved.getId(),
                        saved.getTitle()
                )
        );

        return saved;

    }

}