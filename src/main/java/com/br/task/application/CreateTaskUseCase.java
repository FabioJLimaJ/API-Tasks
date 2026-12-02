package com.br.task.application;

import com.br.task.application.input.CreateTaskInput;
import com.br.task.application.output.TaskOutPut;
import com.br.task.domain.Task;
import com.br.task.domain.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateTaskUseCase {

    private final TaskRepository repository;

    public CreateTaskUseCase(TaskRepository repository){
        this.repository = repository;
    }
    public TaskOutPut execute(CreateTaskInput input){
        var task = new Task(input.titulo(), input.descricao());
        var save = repository.save(task);
        return TaskOutPut.from(save);
    };
}
