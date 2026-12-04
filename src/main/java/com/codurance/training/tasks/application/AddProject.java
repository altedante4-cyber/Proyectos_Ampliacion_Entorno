package com.codurance.training.tasks.application;

import com.codurance.training.tasks.domain.ProjectName;
import com.codurance.training.tasks.domain.TaskRepository;

public final class AddProject {

    private final TaskRepository repository;

    public AddProject(TaskRepository repository) {
        this.repository = repository;
    }

    public void execute(ProjectName name) {
        repository.addProject(name);
    }
}
