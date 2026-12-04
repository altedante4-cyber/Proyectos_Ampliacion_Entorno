package com.codurance.training.tasks.domain;

import org.junit.Test;

import java.time.LocalDate;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public final class TaskTest {

    private static final CreationDate CREATED_ON = new CreationDate(LocalDate.of(2026, 12, 4));

    @Test
    public void starts_pending() {
        Task task = new Task(new TaskId("abc"), new TaskDescription("buy milk"), CREATED_ON);

        assertThat(task.status(), is(TaskStatus.PENDING));
    }

    @Test
    public void can_be_marked_done_and_pending_again() {
        Task task = new Task(new TaskId("abc"), new TaskDescription("buy milk"), CREATED_ON);

        task.markDone();
        assertThat(task.status(), is(TaskStatus.DONE));

        task.markPending();
        assertThat(task.status(), is(TaskStatus.PENDING));
    }

    @Test
    public void exposes_its_value_objects() {
        Task task = new Task(new TaskId("abc"), new TaskDescription("buy milk"), CREATED_ON);

        assertThat(task.id(), is(new TaskId("abc")));
        assertThat(task.description(), is(new TaskDescription("buy milk")));
    }

    @Test
    public void has_no_deadline_by_default() {
        Task task = new Task(new TaskId("abc"), new TaskDescription("buy milk"), CREATED_ON);

        assertThat(task.deadline().isPresent(), is(false));
    }

    @Test
    public void can_be_assigned_a_deadline() {
        Task task = new Task(new TaskId("abc"), new TaskDescription("buy milk"), CREATED_ON);
        Deadline deadline = new Deadline("2026-12-04");

        task.assignDeadline(deadline);

        assertThat(task.deadline().get(), is(deadline));
    }
}
