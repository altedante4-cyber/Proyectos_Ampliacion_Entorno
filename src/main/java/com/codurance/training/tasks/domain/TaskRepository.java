package com.codurance.training.tasks.domain;

import java.util.Optional;

public interface TaskRepository {

    void addProject(ProjectName name);

    void addTask(ProjectName project, Task task);

    Optional<Project> findProject(ProjectName name);

    Optional<Task> findTask(TaskId id);

    Projects projects();
}
