package com.br.task.application;

import com.br.task.application.input.UpdateTaskInput;
import com.br.task.application.output.TaskOutPut;
import com.br.task.domain.TaskId;
import com.br.task.domain.TaskNotFoundException;
import com.br.task.domain.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class UpdateTaskUseCase {
    private final TaskRepository repository;

    public UpdateTaskUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public TaskOutPut execute(TaskId taskId, UpdateTaskInput input){
        var task = repository.findById(taskId).orElseThrow(()-> new TaskNotFoundException(taskId));

        task.update(input.titulo(), input.descricao(), input.status());
        var updated = repository.save(task);
        return TaskOutPut.from(updated);
    }
}
