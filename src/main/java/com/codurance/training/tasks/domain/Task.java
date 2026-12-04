package com.codurance.training.tasks.domain;

public final class Task {

    private final TaskId id;
    private final TaskDescription description;
    private TaskStatus status;

    public Task(TaskId id, TaskDescription description) {
        this.id = id;
        this.description = description;
        this.status = TaskStatus.PENDING;
    }

    public TaskId id() {
        return id;
    }

    public TaskDescription description() {
        return description;
    }

    public TaskStatus status() {
        return status;
    }

    public void markDone() {
        this.status = TaskStatus.DONE;
    }

    public void markPending() {
        this.status = TaskStatus.PENDING;
    }
}
