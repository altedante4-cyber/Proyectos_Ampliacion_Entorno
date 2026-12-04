package com.codurance.training.tasks.application.dto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ProjectView {

    private final String name;
    private final List<TaskView> tasks;

    public ProjectView(String name, List<TaskView> tasks) {
        this.name = name;
        this.tasks = new ArrayList<>(tasks);
    }

    public String name() {
        return name;
    }

    public List<TaskView> tasks() {
        return Collections.unmodifiableList(tasks);
    }
}
