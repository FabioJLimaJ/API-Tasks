package com.br.task.application.input;

import com.br.task.domain.TaskStatus;

import java.util.Optional;

public record UpdateTaskInput(Optional<String> titulo, Optional<String> descricao, Optional<TaskStatus> status){
}
