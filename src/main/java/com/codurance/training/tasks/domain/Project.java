package com.codurance.training.tasks.domain;

import java.util.Collections;
import java.util.Optional;

public final class Project {

    private final ProjectName name;
    private final Tasks tasks;

    public Project(ProjectName name) {
        this(name, new Tasks(Collections.emptyList()));
    }

    public Project(ProjectName name, Tasks tasks) {
        this.name = name;
        this.tasks = tasks;
    }

    public ProjectName name() {
        return name;
    }

    public Tasks tasks() {
        return tasks;
    }

    public Project add(Task task) {
        return new Project(name, tasks.add(task));
    }

    public Project remove(TaskId id) {
        return new Project(name, tasks.remove(id));
    }

    public Optional<Task> find(TaskId id) {
        return tasks.find(id);
    }
}
