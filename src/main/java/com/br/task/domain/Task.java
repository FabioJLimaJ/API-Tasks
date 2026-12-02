package com.br.task.domain;

import lombok.Getter;
import lombok.Setter;
import org.springframework.util.Assert;

import java.util.Optional;

@Getter
@Setter
public class Task {
    private TaskId id;
    private String titulo;
    private Optional<String> descricao;
    private TaskStatus status;


public Task(String titulo, Optional<String> descricao){
    this.id = new TaskId();

    this.titulo = titulo;
    this.descricao = descricao;
    this.status = TaskStatus.PENDENTE;
}

public void update(Optional<String> titulo, Optional<String> descricao, Optional<TaskStatus> status){
    titulo.ifPresent(this::setTitulo);
    descricao.ifPresent(d -> this.setDescricao(Optional.of(d)));
    status.ifPresent(this::setStatus);
}


}

