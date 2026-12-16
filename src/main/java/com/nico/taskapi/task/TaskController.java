package com.nico.taskapi.task;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

    @GetMapping
    public List<TaskResponse> list() {
        return List.of(
            new TaskResponse(1L, "Configurar entorno Java 25 en Fedora", true),
            new TaskResponse(2L, "Dockerizar API y subir a GitHub + GitLab", false)
        );
    }
}
