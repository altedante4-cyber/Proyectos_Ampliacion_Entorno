package com.codurance.training.tasks.application;

import com.codurance.training.tasks.application.dto.TaskView;
import com.codurance.training.tasks.domain.Project;
import com.codurance.training.tasks.domain.Task;
import com.codurance.training.tasks.domain.TaskRepository;
import com.codurance.training.tasks.domain.TaskStatus;

import java.time.Clock;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class TodayTasks {

    private final TaskRepository repository;
    private final Clock clock;

    public TodayTasks(TaskRepository repository, Clock clock) {
        this.repository = repository;
        this.clock = clock;
    }

    public List<TaskView> execute() {
        LocalDate today = LocalDate.now(clock);
        List<TaskView> views = new ArrayList<>();
        for (Project project : repository.projects()) {
            for (Task task : project.tasks()) {
                if (isPendingAndDueToday(task, today)) {
                    views.add(TaskViewMapper.toView(task));
                }
            }
        }
        return views;
    }

    private boolean isPendingAndDueToday(Task task, LocalDate today) {
        return task.status() == TaskStatus.PENDING
                && task.deadline().map(deadline -> deadline.isOn(today)).orElse(false);
    }
}
