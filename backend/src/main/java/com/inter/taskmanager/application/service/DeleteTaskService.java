package com.inter.taskmanager.application.service;

import org.springframework.stereotype.Service;

import com.inter.taskmanager.domain.repository.TaskRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class DeleteTaskService {

    private final TaskRepository repository;

    public void delete(
            Long id
    ) {

        repository.deleteById(id);

    }

}