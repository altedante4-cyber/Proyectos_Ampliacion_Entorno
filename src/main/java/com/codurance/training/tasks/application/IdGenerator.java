package com.codurance.training.tasks.application;

import com.codurance.training.tasks.domain.TaskId;

public interface IdGenerator {

    TaskId next();
}
