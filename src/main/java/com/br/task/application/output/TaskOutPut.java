package com.br.task.application.output;

import com.br.task.domain.Task;

import java.util.Optional;

public record TaskOutPut(String id, String titulo, Optional<String> descricao, String status) {
    public static TaskOutPut from(Task task) {
        return new TaskOutPut(task.getId().id().toString(),
                task.getTitulo(),
                task.getDescricao(),
                task.getStatus().name());
    }
}
