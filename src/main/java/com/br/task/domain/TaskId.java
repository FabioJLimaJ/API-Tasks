package com.br.task.domain;

import org.springframework.util.Assert;

import java.util.UUID;

public record TaskId(UUID id){

    public TaskId{
        Assert.notNull(id, "id deve ser not nul");
    }

    public TaskId(){
        this(UUID.randomUUID());
    }


}
