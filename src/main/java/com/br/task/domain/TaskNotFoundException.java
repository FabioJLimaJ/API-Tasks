package com.br.task.domain;

public class TaskNotFoundException extends RuntimeException {
    public TaskNotFoundException(TaskId id) {
        super("Task com id " + id + " nao encontrado" );
    }
}
