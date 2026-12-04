package com.codurance.training.tasks.domain;

import org.junit.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public final class TaskTest {

    @Test
    public void starts_pending() {
        Task task = new Task(new TaskId("abc"), new TaskDescription("buy milk"));

        assertThat(task.status(), is(TaskStatus.PENDING));
    }

    @Test
    public void can_be_marked_done_and_pending_again() {
        Task task = new Task(new TaskId("abc"), new TaskDescription("buy milk"));

        task.markDone();
        assertThat(task.status(), is(TaskStatus.DONE));

        task.markPending();
        assertThat(task.status(), is(TaskStatus.PENDING));
    }

    @Test
    public void exposes_its_value_objects() {
        Task task = new Task(new TaskId("abc"), new TaskDescription("buy milk"));

        assertThat(task.id(), is(new TaskId("abc")));
        assertThat(task.description(), is(new TaskDescription("buy milk")));
    }
}
