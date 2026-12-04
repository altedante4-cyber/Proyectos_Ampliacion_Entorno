package com.codurance.training.tasks.application;

import com.codurance.training.tasks.application.dto.TaskView;
import com.codurance.training.tasks.domain.Task;
import com.codurance.training.tasks.domain.TaskStatus;

public final class TaskViewMapper {

    private TaskViewMapper() {
    }

    public static TaskView toView(Task task) {
        return new TaskView(
                task.id().toString(),
                task.description().toString(),
                task.status() == TaskStatus.DONE);
    }
}
