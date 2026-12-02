package com.br.task.application.input;

import java.util.Optional;

public record CreateTaskInput(String titulo, Optional<String> descricao) {
}
