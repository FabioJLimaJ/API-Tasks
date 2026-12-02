package com.br.task.http.request;

import com.br.task.application.input.UpdateTaskInput;
import com.br.task.domain.TaskStatus;

import java.util.Optional;

public record UpdateTaskRequest(
        Optional<String> titulo,
        Optional<String> descricao,
        Optional<String> status

) {

    public UpdateTaskInput toInput(){
        return new UpdateTaskInput(titulo, descricao, status.map(TaskStatus::valueOf));
    }
}
