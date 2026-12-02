package com.br.task.http.response;


import com.br.task.application.output.TaskOutPut;
import com.fasterxml.jackson.annotation.JsonInclude;


public record TaskResponse(String id, String titulo, String descricao, String status) {

    public static TaskResponse from(TaskOutPut output){
        return new TaskResponse(
                output.id(),
                output.titulo(),
                output.descricao().orElse(null),
                output.status());
    }
}
