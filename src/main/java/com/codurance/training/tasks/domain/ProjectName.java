package com.codurance.training.tasks.domain;

import java.util.Objects;

public final class ProjectName {

    private final String value;

    public ProjectName(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("A project name cannot be blank.");
        }
        this.value = value;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProjectName)) {
            return false;
        }
        ProjectName that = (ProjectName) other;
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
