package com.codurance.training.tasks.application;

import com.codurance.training.tasks.application.dto.TaskGroupView;
import com.codurance.training.tasks.application.dto.TaskView;
import com.codurance.training.tasks.domain.Task;
import com.codurance.training.tasks.domain.TaskRepository;
import com.codurance.training.tasks.domain.Tasks;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ViewByDeadline implements TaskGroupQuery {

    private static final String NO_DEADLINE = "No deadline";

    private final TaskRepository repository;

    public ViewByDeadline(TaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<TaskGroupView> execute() {
        Tasks sorted = repository.projects().tasks().sortedByDeadline();
        Map<String, List<TaskView>> groups = new LinkedHashMap<>();
        for (Task task : sorted) {
            String title = task.deadline().map(deadline -> deadline.toString()).orElse(NO_DEADLINE);
            groups.computeIfAbsent(title, key -> new ArrayList<>()).add(TaskViewMapper.toView(task));
        }
        return toViews(groups);
    }

    private List<TaskGroupView> toViews(Map<String, List<TaskView>> groups) {
        List<TaskGroupView> views = new ArrayList<>();
        for (Map.Entry<String, List<TaskView>> group : groups.entrySet()) {
            views.add(new TaskGroupView(group.getKey(), group.getValue()));
        }
        return views;
    }
}
