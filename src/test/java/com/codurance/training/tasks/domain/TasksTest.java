package com.codurance.training.tasks.domain;

import org.junit.Test;

import java.util.Collections;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public final class TasksTest {

    private static final TaskId ID = new TaskId("abc");
    private static final Task TASK = new Task(ID, new TaskDescription("buy milk"));

    @Test
    public void adds_a_task() {
        Tasks tasks = new Tasks(Collections.emptyList()).add(TASK);

        assertThat(tasks.find(ID).isPresent(), is(true));
    }

    @Test
    public void finds_a_task_by_id() {
        Tasks tasks = new Tasks(Collections.emptyList()).add(TASK);

        assertThat(tasks.find(ID).get(), is(TASK));
    }

    @Test
    public void removes_a_task_by_id() {
        Tasks tasks = new Tasks(Collections.emptyList()).add(TASK).remove(ID);

        assertThat(tasks.find(ID).isPresent(), is(false));
    }
}
