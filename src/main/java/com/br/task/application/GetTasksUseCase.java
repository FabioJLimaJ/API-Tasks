package com.br.task.application;

import com.br.task.application.input.CreateTaskInput;
import com.br.task.application.output.TaskOutPut;
import com.br.task.domain.Task;
import com.br.task.domain.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetTasksUseCase {
    private final TaskRepository repository;

    public GetTasksUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public List<TaskOutPut> execute(){
        return repository.findAll().stream().map(TaskOutPut::from).toList();
    }
}
