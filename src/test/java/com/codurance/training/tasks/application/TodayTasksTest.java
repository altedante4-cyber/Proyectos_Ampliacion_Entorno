package com.codurance.training.tasks.application;

import com.codurance.training.tasks.application.dto.TaskView;
import com.codurance.training.tasks.domain.CreationDate;
import com.codurance.training.tasks.domain.Deadline;
import com.codurance.training.tasks.domain.ProjectName;
import com.codurance.training.tasks.domain.Task;
import com.codurance.training.tasks.domain.TaskDescription;
import com.codurance.training.tasks.domain.TaskId;
import com.codurance.training.tasks.domain.TaskRepository;
import com.codurance.training.tasks.infrastructure.persistence.InMemoryTaskRepository;
import org.junit.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public final class TodayTasksTest {

    private static final Clock CLOCK = Clock.fixed(Instant.parse("2026-12-04T10:00:00Z"), ZoneOffset.UTC);
    private static final ProjectName PROJECT = new ProjectName("Home");

    private final TaskRepository repository = new InMemoryTaskRepository();

    @Test
    public void returns_only_pending_tasks_due_today() {
        addTask("a", "due today", "2026-12-04");
        addTask("b", "due tomorrow", "2026-12-05");
        addTask("c", "no deadline", null);
        Task done = addTask("d", "done today", "2026-12-04");
        done.markDone();

        List<TaskView> views = new TodayTasks(repository, CLOCK).execute();

        assertThat(views.size(), is(1));
        assertThat(views.get(0).id(), is("a"));
    }

    @Test
    public void returns_nothing_when_no_task_is_due_today() {
        addTask("a", "due tomorrow", "2026-12-05");

        assertThat(new TodayTasks(repository, CLOCK).execute().isEmpty(), is(true));
    }

    private Task addTask(String id, String description, String deadline) {
        if (!repository.findProject(PROJECT).isPresent()) {
            repository.addProject(PROJECT);
        }
        Task task = new Task(
                new TaskId(id), new TaskDescription(description), new CreationDate(LocalDate.of(2026, 12, 4)));
        if (deadline != null) {
            task.assignDeadline(new Deadline(deadline));
        }
        repository.addTask(PROJECT, task);
        return task;
    }
}
