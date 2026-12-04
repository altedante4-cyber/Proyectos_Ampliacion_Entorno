package com.codurance.training.tasks.domain;

import java.time.LocalDate;
import java.util.Objects;

public final class CreationDate implements Comparable<CreationDate> {

    private final LocalDate date;

    public CreationDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("A creation date cannot be null.");
        }
        this.date = date;
    }

    @Override
    public int compareTo(CreationDate other) {
        return date.compareTo(other.date);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreationDate)) {
            return false;
        }
        CreationDate that = (CreationDate) other;
        return date.equals(that.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(date);
    }

    @Override
    public String toString() {
        return date.toString();
    }
}
