package com.codurance.training.tasks.domain;

import java.util.Objects;
import java.util.regex.Pattern;

public final class TaskId {

    private static final Pattern VALID_FORMAT = Pattern.compile("[A-Za-z0-9]+");

    private final String value;

    public TaskId(String value) {
        if (value == null || !VALID_FORMAT.matcher(value).matches()) {
            throw new InvalidTaskIdException("A task ID must be alphanumeric without spaces or special characters.");
        }
        this.value = value;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskId)) {
            return false;
        }
        TaskId that = (TaskId) other;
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
