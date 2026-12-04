package com.codurance.training.tasks.domain;

import java.util.Objects;

public final class TaskDescription {

    private final String value;

    public TaskDescription(String value) {
        if (value == null) {
            throw new IllegalArgumentException("A task description cannot be null.");
        }
        this.value = value;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskDescription)) {
            return false;
        }
        TaskDescription that = (TaskDescription) other;
        return value.equals(that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}
