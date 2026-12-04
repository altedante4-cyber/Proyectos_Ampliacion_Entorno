package com.codurance.training.tasks.domain;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Objects;

public final class Deadline implements Comparable<Deadline> {

    private final LocalDate date;

    public Deadline(String value) {
        try {
            this.date = LocalDate.parse(value);
        } catch (DateTimeParseException e) {
            throw new InvalidDeadlineException("A deadline must use the yyyy-MM-dd format.");
        }
    }

    public Deadline(LocalDate date) {
        if (date == null) {
            throw new InvalidDeadlineException("A deadline cannot be null.");
        }
        this.date = date;
    }

    public boolean isOn(LocalDate date) {
        return this.date.equals(date);
    }

    @Override
    public int compareTo(Deadline other) {
        return date.compareTo(other.date);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Deadline)) {
            return false;
        }
        Deadline that = (Deadline) other;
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
