package com.codurance.training.tasks.application;

import com.codurance.training.tasks.application.dto.ProjectView;
import com.codurance.training.tasks.application.dto.TaskView;
import com.codurance.training.tasks.domain.Project;
import com.codurance.training.tasks.domain.Task;
import com.codurance.training.tasks.domain.TaskRepository;
import com.codurance.training.tasks.domain.TaskStatus;

import java.util.ArrayList;
import java.util.List;

public final class ShowTasks {

    private final TaskRepository repository;

    public ShowTasks(TaskRepository repository) {
        this.repository = repository;
    }

    public List<ProjectView> execute() {
        List<ProjectView> views = new ArrayList<>();
        for (Project project : repository.projects()) {
            views.add(projectView(project));
        }
        return views;
    }

    private ProjectView projectView(Project project) {
        List<TaskView> tasks = new ArrayList<>();
        for (Task task : project.tasks()) {
            tasks.add(new TaskView(
                    task.id().toString(),
                    task.description().toString(),
                    task.status() == TaskStatus.DONE));
        }
        return new ProjectView(project.name().toString(), tasks);
    }
}
