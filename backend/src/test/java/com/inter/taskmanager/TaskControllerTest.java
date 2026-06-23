package com.inter.taskmanager;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.inter.taskmanager.api.HealthController;
import com.inter.taskmanager.api.TaskController;
import com.inter.taskmanager.application.service.CreateTaskService;
import com.inter.taskmanager.application.service.DeleteTaskService;
import com.inter.taskmanager.application.service.ListTaskService;
import com.inter.taskmanager.application.service.UpdateTaskService;
import com.inter.taskmanager.domain.model.Task;
import com.inter.taskmanager.domain.model.TaskStatus;

@WebMvcTest(controllers = {TaskController.class, HealthController.class})
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CreateTaskService createTaskService;

    @MockitoBean
    private ListTaskService listTaskService;

    @MockitoBean
    private UpdateTaskService updateTaskService;

    @MockitoBean
    private DeleteTaskService deleteTaskService;

    @Test
    void shouldReturnHealthStatus() throws Exception {
        mockMvc.perform(get("/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    void shouldCreateTask() throws Exception {
        Task task = Task.builder()
                .id(1L)
                .title("Task")
                .description("Description")
                .status(TaskStatus.PENDING)
                .createdAt(LocalDateTime.of(2026, 6, 23, 10, 0))
                .build();

        when(createTaskService.create(anyString(), anyString())).thenReturn(task);

        mockMvc.perform(post("/tasks")
                        .contentType("application/json")
                        .content("""
                                {
                                  "title": "Task",
                                  "description": "Description"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Task"))
                .andExpect(jsonPath("$.status").value("PENDING"));

        verify(createTaskService).create("Task", "Description");
    }

    @Test
    void shouldListTasks() throws Exception {
        Task task = Task.builder()
                .id(1L)
                .title("Task")
                .description("Description")
                .status(TaskStatus.PENDING)
                .createdAt(LocalDateTime.of(2026, 6, 23, 10, 0))
                .build();

        when(listTaskService.list()).thenReturn(List.of(task));

        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("Task"))
                .andExpect(jsonPath("$[0].status").value("PENDING"));
    }


}
