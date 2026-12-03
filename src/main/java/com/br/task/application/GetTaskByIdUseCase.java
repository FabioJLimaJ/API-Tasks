package com.br.task.application;

import com.br.task.application.output.TaskOutPut;
import com.br.task.domain.TaskId;
import com.br.task.domain.TaskNotFoundException;
import com.br.task.domain.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class GetTaskByIdUseCase {

    private final TaskRepository repository;

    public GetTaskByIdUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public TaskOutPut execute(TaskId id){
        return repository.findById(id).map(TaskOutPut::from).orElseThrow(() -> new TaskNotFoundException(id));
    }
}
