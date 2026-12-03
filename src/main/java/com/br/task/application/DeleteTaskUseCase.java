package com.br.task.application;

import com.br.task.domain.TaskId;
import com.br.task.domain.TaskNotFoundException;
import com.br.task.domain.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class DeleteTaskUseCase {

    private final TaskRepository repository;

    public DeleteTaskUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public void execute(TaskId taskId) {
        if (repository.findById(taskId).isEmpty()) {
            throw new TaskNotFoundException(taskId);
        }
        repository.delete(taskId);

    }
}
