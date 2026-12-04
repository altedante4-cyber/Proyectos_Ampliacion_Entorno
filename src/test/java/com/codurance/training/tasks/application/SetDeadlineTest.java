package com.codurance.training.tasks.application;

import com.codurance.training.tasks.domain.CreationDate;
import com.codurance.training.tasks.domain.Deadline;
import com.codurance.training.tasks.domain.ProjectName;
import com.codurance.training.tasks.domain.Task;
import com.codurance.training.tasks.domain.TaskDescription;
import com.codurance.training.tasks.domain.TaskId;
import com.codurance.training.tasks.domain.TaskNotFoundException;
import com.codurance.training.tasks.domain.TaskRepository;
import com.codurance.training.tasks.infrastructure.persistence.InMemoryTaskRepository;
import org.junit.Test;

import java.time.LocalDate;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public final class SetDeadlineTest {

    @Test
    public void assigns_a_deadline_to_an_existing_task() {
        TaskRepository repository = new InMemoryTaskRepository();
        ProjectName project = new ProjectName("Home");
        TaskId id = new TaskId("abc");
        repository.addProject(project);
        repository.addTask(project, new Task(
                id, new TaskDescription("buy milk"), new CreationDate(LocalDate.of(2026, 12, 4))));

        new SetDeadline(repository).execute(id, new Deadline("2026-12-04"));

        assertThat(repository.findTask(id).get().deadline().get().toString(), is("2026-12-04"));
    }

    @Test(expected = TaskNotFoundException.class)
    public void fails_when_the_task_does_not_exist() {
        TaskRepository repository = new InMemoryTaskRepository();

        new SetDeadline(repository).execute(new TaskId("abc"), new Deadline("2026-12-04"));
    }
}
