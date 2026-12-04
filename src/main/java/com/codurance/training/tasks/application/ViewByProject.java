package com.codurance.training.tasks.application;

import com.codurance.training.tasks.application.dto.TaskGroupView;
import com.codurance.training.tasks.application.dto.TaskView;
import com.codurance.training.tasks.domain.Project;
import com.codurance.training.tasks.domain.Task;
import com.codurance.training.tasks.domain.TaskRepository;

import java.util.ArrayList;
import java.util.List;

public final class ViewByProject implements TaskGroupQuery {

    private final TaskRepository repository;

    public ViewByProject(TaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<TaskGroupView> execute() {
        List<TaskGroupView> groups = new ArrayList<>();
        for (Project project : repository.projects()) {
            List<TaskView> tasks = new ArrayList<>();
            for (Task task : project.tasks()) {
                tasks.add(TaskViewMapper.toView(task));
            }
            groups.add(new TaskGroupView(project.name().toString(), tasks));
        }
        return groups;
    }
}
