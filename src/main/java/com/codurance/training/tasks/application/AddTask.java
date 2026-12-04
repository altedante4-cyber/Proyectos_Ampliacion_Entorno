package com.codurance.training.tasks.application;

import com.codurance.training.tasks.domain.CreationDate;
import com.codurance.training.tasks.domain.DuplicateTaskIdException;
import com.codurance.training.tasks.domain.ProjectName;
import com.codurance.training.tasks.domain.ProjectNotFoundException;
import com.codurance.training.tasks.domain.Task;
import com.codurance.training.tasks.domain.TaskDescription;
import com.codurance.training.tasks.domain.TaskId;
import com.codurance.training.tasks.domain.TaskRepository;

import java.time.Clock;
import java.time.LocalDate;

public final class AddTask {

    private final TaskRepository repository;
    private final Clock clock;

    public AddTask(TaskRepository repository, Clock clock) {
        this.repository = repository;
        this.clock = clock;
    }

    public void execute(ProjectName project, TaskId id, TaskDescription description) {
        if (!repository.findProject(project).isPresent()) {
            throw new ProjectNotFoundException();
        }
        if (repository.findTask(id).isPresent()) {
            throw new DuplicateTaskIdException();
        }
        CreationDate createdOn = new CreationDate(LocalDate.now(clock));
        repository.addTask(project, new Task(id, description, createdOn));
    }
}
