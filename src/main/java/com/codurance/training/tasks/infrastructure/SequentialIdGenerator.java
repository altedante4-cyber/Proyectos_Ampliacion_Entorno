package com.codurance.training.tasks.infrastructure;

import com.codurance.training.tasks.application.IdGenerator;
import com.codurance.training.tasks.domain.TaskId;

public final class SequentialIdGenerator implements IdGenerator {

    private long lastId = 0;

    @Override
    public TaskId next() {
        return new TaskId(Long.toString(++lastId));
    }
}
