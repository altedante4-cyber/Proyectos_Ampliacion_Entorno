package com.codurance.training.tasks.application;

import com.codurance.training.tasks.domain.DuplicateTaskIdException;
import com.codurance.training.tasks.domain.ProjectName;
import com.codurance.training.tasks.domain.ProjectNotFoundException;
import com.codurance.training.tasks.domain.Task;
import com.codurance.training.tasks.domain.TaskDescription;
import com.codurance.training.tasks.domain.TaskId;
import com.codurance.training.tasks.domain.TaskRepository;

public final class AddTask {

    private final TaskRepository repository;

    public AddTask(TaskRepository repository) {
        this.repository = repository;
    }

    public void execute(ProjectName project, TaskId id, TaskDescription description) {
        if (!repository.findProject(project).isPresent()) {
            throw new ProjectNotFoundException();
        }
        if (repository.findTask(id).isPresent()) {
            throw new DuplicateTaskIdException();
        }
        repository.addTask(project, new Task(id, description));
    }
}
