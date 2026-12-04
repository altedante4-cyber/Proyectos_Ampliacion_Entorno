package com.codurance.training.tasks.domain;

public final class InvalidDeadlineException extends RuntimeException {

    public InvalidDeadlineException(String message) {
        super(message);
    }
}
