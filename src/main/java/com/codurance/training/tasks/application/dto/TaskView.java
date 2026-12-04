package com.codurance.training.tasks.application.dto;

public final class TaskView {

    private final String id;
    private final String description;
    private final boolean done;

    public TaskView(String id, String description, boolean done) {
        this.id = id;
        this.description = description;
        this.done = done;
    }

    public String id() {
        return id;
    }

    public String description() {
        return description;
    }

    public boolean done() {
        return done;
    }
}
