package com.codurance.training.tasks.application;

import com.codurance.training.tasks.domain.TaskId;
import com.codurance.training.tasks.domain.TaskNotFoundException;
import com.codurance.training.tasks.domain.TaskRepository;

public final class DeleteTask {

    private final TaskRepository repository;

    public DeleteTask(TaskRepository repository) {
        this.repository = repository;
    }

    public void execute(TaskId id) {
        repository.findTask(id).orElseThrow(TaskNotFoundException::new);
        repository.removeTask(id);
    }
}
