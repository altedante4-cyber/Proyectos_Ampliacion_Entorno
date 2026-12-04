package com.codurance.training.tasks.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

public final class Tasks implements Iterable<Task> {

    private final List<Task> tasks;

    public Tasks(List<Task> tasks) {
        this.tasks = new ArrayList<>(tasks);
    }

    public Tasks add(Task task) {
        List<Task> updated = new ArrayList<>(tasks);
        updated.add(task);
        return new Tasks(updated);
    }

    public Tasks remove(TaskId id) {
        List<Task> updated = new ArrayList<>(tasks);
        updated.removeIf(task -> task.id().equals(id));
        return new Tasks(updated);
    }

    public Optional<Task> find(TaskId id) {
        return tasks.stream().filter(task -> task.id().equals(id)).findFirst();
    }

    public Tasks sortedByCreation() {
        List<Task> sorted = new ArrayList<>(tasks);
        sorted.sort(Comparator.comparing(Task::createdOn));
        return new Tasks(sorted);
    }

    public Tasks sortedByDeadline() {
        List<Task> sorted = new ArrayList<>(tasks);
        sorted.sort(Comparator.comparing(
                task -> task.deadline().orElse(null),
                Comparator.nullsLast(Comparator.naturalOrder())));
        return new Tasks(sorted);
    }

    @Override
    public Iterator<Task> iterator() {
        return Collections.unmodifiableList(tasks).iterator();
    }
}
