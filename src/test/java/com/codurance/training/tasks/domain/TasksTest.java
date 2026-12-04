package com.codurance.training.tasks.domain;

import org.junit.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.is;

public final class TasksTest {

    private static final TaskId ID = new TaskId("abc");
    private static final Task TASK = new Task(
            ID, new TaskDescription("buy milk"), new CreationDate(LocalDate.of(2026, 12, 4)));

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

    @Test
    public void sorts_tasks_by_creation_date() {
        Task later = task("later", LocalDate.of(2026, 12, 5));
        Task earlier = task("earlier", LocalDate.of(2026, 12, 3));
        Tasks tasks = new Tasks(Collections.emptyList()).add(later).add(earlier);

        assertThat(ids(tasks.sortedByCreation()), contains("earlier", "later"));
    }

    @Test
    public void sorts_tasks_by_deadline_leaving_undated_tasks_last() {
        Task due = task("due", LocalDate.of(2026, 12, 4));
        due.assignDeadline(new Deadline("2026-12-04"));
        Task later = task("later", LocalDate.of(2026, 12, 4));
        later.assignDeadline(new Deadline("2026-12-05"));
        Task undated = task("undated", LocalDate.of(2026, 12, 4));
        Tasks tasks = new Tasks(Collections.emptyList()).add(undated).add(later).add(due);

        assertThat(ids(tasks.sortedByDeadline()), contains("due", "later", "undated"));
    }

    private Task task(String id, LocalDate createdOn) {
        return new Task(new TaskId(id), new TaskDescription(id), new CreationDate(createdOn));
    }

    private List<String> ids(Tasks tasks) {
        List<String> ids = new ArrayList<>();
        for (Task task : tasks) {
            ids.add(task.id().toString());
        }
        return ids;
    }
}
