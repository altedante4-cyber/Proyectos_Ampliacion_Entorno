package com.codurance.training.tasks.infrastructure.persistence;

import com.codurance.training.tasks.domain.Project;
import com.codurance.training.tasks.domain.ProjectName;
import com.codurance.training.tasks.domain.Projects;
import com.codurance.training.tasks.domain.Task;
import com.codurance.training.tasks.domain.TaskId;
import com.codurance.training.tasks.domain.TaskRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public final class InMemoryTaskRepository implements TaskRepository {

    private final Map<ProjectName, Project> projects = new LinkedHashMap<>();

    @Override
    public void addProject(ProjectName name) {
        projects.put(name, new Project(name));
    }

    @Override
    public void addTask(ProjectName projectName, Task task) {
        Project project = projects.get(projectName);
        projects.put(projectName, project.add(task));
    }

    @Override
    public void removeTask(TaskId id) {
        for (Map.Entry<ProjectName, Project> entry : projects.entrySet()) {
            Project project = entry.getValue();
            if (project.find(id).isPresent()) {
                projects.put(entry.getKey(), project.remove(id));
                return;
            }
        }
    }

    @Override
    public Optional<Project> findProject(ProjectName name) {
        return Optional.ofNullable(projects.get(name));
    }

    @Override
    public Optional<Task> findTask(TaskId id) {
        for (Project project : projects.values()) {
            Optional<Task> task = project.find(id);
            if (task.isPresent()) {
                return task;
            }
        }
        return Optional.empty();
    }

    @Override
    public Projects projects() {
        return new Projects(new ArrayList<>(projects.values()));
    }
}
