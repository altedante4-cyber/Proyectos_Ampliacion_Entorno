package com.codurance.training.tasks.application;

import com.codurance.training.tasks.domain.Task;
import com.codurance.training.tasks.domain.TaskId;
import com.codurance.training.tasks.domain.TaskNotFoundException;
import com.codurance.training.tasks.domain.TaskRepository;

public final class UncheckTask {

    private final TaskRepository repository;

    public UncheckTask(TaskRepository repository) {
        this.repository = repository;
    }

    public void execute(TaskId id) {
        Task task = repository.findTask(id).orElseThrow(TaskNotFoundException::new);
        task.markPending();
    }
}
