package com.br.task.http.request;

import com.br.task.application.input.CreateTaskInput;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.Optional;

public record CreateTaskRequest(
        @NotBlank
        @Size(min = 5, max = 180)
        String titulo,
        Optional<@Size(max = 500) String> descricao) {

    public CreateTaskInput toInput(){
        return new CreateTaskInput(titulo, descricao);
    }
}
