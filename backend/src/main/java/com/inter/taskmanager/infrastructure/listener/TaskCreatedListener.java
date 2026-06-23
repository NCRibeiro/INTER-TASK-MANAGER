package com.inter.taskmanager.infrastructure.listener;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.inter.taskmanager.application.event.TaskCreatedEvent;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component

public class TaskCreatedListener {

    @EventListener

    public void handle(
            TaskCreatedEvent event
    ) {

        log.info(
                "TASK_CREATED id={} title={}",
                event.taskId(),
                event.title()
        );

    }

}