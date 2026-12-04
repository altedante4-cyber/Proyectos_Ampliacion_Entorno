package com.codurance.training.tasks.application;

import com.codurance.training.tasks.domain.DuplicateTaskIdException;
import com.codurance.training.tasks.domain.ProjectName;
import com.codurance.training.tasks.domain.ProjectNotFoundException;
import com.codurance.training.tasks.domain.TaskDescription;
import com.codurance.training.tasks.domain.TaskId;
import com.codurance.training.tasks.domain.TaskRepository;
import com.codurance.training.tasks.infrastructure.persistence.InMemoryTaskRepository;
import org.junit.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public final class AddTaskTest {

    private static final Clock CLOCK = Clock.fixed(Instant.parse("2026-12-04T10:00:00Z"), ZoneOffset.UTC);

    private final TaskRepository repository = new InMemoryTaskRepository();
    private final ProjectName project = new ProjectName("Home");

    @Test
    public void adds_a_task_with_the_given_id() {
        repository.addProject(project);

        new AddTask(repository, CLOCK).execute(project, new TaskId("abc"), new TaskDescription("buy milk"));

        assertThat(repository.findTask(new TaskId("abc")).isPresent(), is(true));
    }

    @Test(expected = DuplicateTaskIdException.class)
    public void rejects_a_duplicate_id() {
        repository.addProject(project);
        AddTask addTask = new AddTask(repository, CLOCK);
        addTask.execute(project, new TaskId("abc"), new TaskDescription("one"));

        addTask.execute(project, new TaskId("abc"), new TaskDescription("two"));
    }

    @Test(expected = ProjectNotFoundException.class)
    public void rejects_an_unknown_project() {
        new AddTask(repository, CLOCK).execute(project, new TaskId("abc"), new TaskDescription("buy milk"));
    }
}
