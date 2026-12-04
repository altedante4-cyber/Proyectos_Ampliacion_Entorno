package com.codurance.training.tasks.application;

import com.codurance.training.tasks.domain.ProjectName;
import com.codurance.training.tasks.domain.ProjectNotFoundException;
import com.codurance.training.tasks.domain.Task;
import com.codurance.training.tasks.domain.TaskDescription;
import com.codurance.training.tasks.domain.TaskRepository;

public final class AddTask {

    private final TaskRepository repository;
    private final IdGenerator idGenerator;

    public AddTask(TaskRepository repository, IdGenerator idGenerator) {
        this.repository = repository;
        this.idGenerator = idGenerator;
    }

    public void execute(ProjectName project, TaskDescription description) {
        if (!repository.findProject(project).isPresent()) {
            throw new ProjectNotFoundException();
        }
        repository.addTask(project, new Task(idGenerator.next(), description));
    }
}
