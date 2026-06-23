package com.inter.taskmanager.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.inter.taskmanager.domain.model.Task;
import com.inter.taskmanager.domain.repository.TaskRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class ListTaskService {

    private final TaskRepository repository;

    public List<Task> list() {
        return repository.findAll();
    }

}