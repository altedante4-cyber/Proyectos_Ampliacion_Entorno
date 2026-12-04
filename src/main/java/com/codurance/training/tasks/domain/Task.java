package com.codurance.training.tasks.domain;

import java.util.Optional;

public final class Task {

    private final TaskId id;
    private final TaskDescription description;
    private TaskStatus status;
    private Deadline deadline;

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

    public Optional<Deadline> deadline() {
        return Optional.ofNullable(deadline);
    }

    public void assignDeadline(Deadline deadline) {
        this.deadline = deadline;
    }

    public void markDone() {
        this.status = TaskStatus.DONE;
    }

    public void markPending() {
        this.status = TaskStatus.PENDING;
    }
}
