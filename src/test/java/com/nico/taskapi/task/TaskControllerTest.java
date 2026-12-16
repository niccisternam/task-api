package com.nico.taskapi.task;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaskControllerTest {

    @Test
    void shouldReturnInitialTasks() {
        var controller = new TaskController();

        List<TaskResponse> tasks = controller.list();

        assertThat(tasks).hasSize(2);
        assertThat(tasks.getFirst().title()).isEqualTo("Configurar entorno Java 25 en Fedora");
        assertThat(tasks.getFirst().completed()).isTrue();
    }
}
