package com.inter.taskmanager.api;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.inter.taskmanager.api.dto.CreateTaskRequest;
import com.inter.taskmanager.api.dto.TaskResponse;
import com.inter.taskmanager.api.dto.UpdateTaskRequest;
import com.inter.taskmanager.application.service.CreateTaskService;
import com.inter.taskmanager.application.service.DeleteTaskService;
import com.inter.taskmanager.application.service.ListTaskService;
import com.inter.taskmanager.application.service.UpdateTaskService;
import com.inter.taskmanager.domain.model.Task;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor

public class TaskController {

private final CreateTaskService service;

private final ListTaskService listService;

private final UpdateTaskService updateService;

private final DeleteTaskService deleteService;

@PostMapping
@ResponseStatus(HttpStatus.CREATED)
public TaskResponse create(

        @Valid
        @RequestBody
        CreateTaskRequest request

) {

    Task task =
            service.create(
                    request.title(),
                    request.description()
            );

    return new TaskResponse(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.getStatus(),
            task.getCreatedAt()
    );

}

@GetMapping
public List<TaskResponse> list() {

    return listService
            .list()
            .stream()
            .map(task -> new TaskResponse(
                    task.getId(),
                    task.getTitle(),
                    task.getDescription(),
                    task.getStatus(),
                    task.getCreatedAt()
            ))
            .toList();

}

@PutMapping("/{id}")
public TaskResponse update(

        @PathVariable
        Long id,

        @RequestBody
        UpdateTaskRequest request

) {

    Task task =
            updateService.update(
                    id,
                    request.title(),
                    request.description(),
                    request.status()
            );

    return new TaskResponse(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.getStatus(),
            task.getCreatedAt()
    );

}

@DeleteMapping("/{id}")
@ResponseStatus(HttpStatus.NO_CONTENT)

public void delete(

        @PathVariable
        Long id

) {

    deleteService.delete(id);

}


}
