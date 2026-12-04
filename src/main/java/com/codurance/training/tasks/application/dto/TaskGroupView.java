package com.codurance.training.tasks.application.dto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class TaskGroupView {

    private final String title;
    private final List<TaskView> tasks;

    public TaskGroupView(String title, List<TaskView> tasks) {
        this.title = title;
        this.tasks = new ArrayList<>(tasks);
    }

    public String title() {
        return title;
    }

    public List<TaskView> tasks() {
        return Collections.unmodifiableList(tasks);
    }
}
