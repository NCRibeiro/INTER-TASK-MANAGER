package com.inter.taskmanager.application.service;

import org.springframework.stereotype.Service;

import com.inter.taskmanager.domain.model.Task;
import com.inter.taskmanager.domain.model.TaskStatus;
import com.inter.taskmanager.domain.repository.TaskRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class UpdateTaskService {

    private final TaskRepository repository;

    public Task update(
            Long id,
            String title,
            String description,
            TaskStatus status
    ) {

        Task task =
                repository.findById(id)
                        .orElseThrow();

        task.setTitle(title);

        task.setDescription(description);

        task.setStatus(status);

        return repository.save(task);

    }

}
