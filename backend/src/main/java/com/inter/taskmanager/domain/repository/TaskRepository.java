package com.inter.taskmanager.domain.repository;

import com.inter.taskmanager.domain.model.Task;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository
        extends JpaRepository<Task, Long> {

}