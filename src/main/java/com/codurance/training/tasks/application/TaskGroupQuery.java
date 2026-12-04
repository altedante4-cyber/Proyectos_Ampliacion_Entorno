package com.codurance.training.tasks.application;

import com.codurance.training.tasks.application.dto.TaskGroupView;

import java.util.List;

public interface TaskGroupQuery {

    List<TaskGroupView> execute();
}
