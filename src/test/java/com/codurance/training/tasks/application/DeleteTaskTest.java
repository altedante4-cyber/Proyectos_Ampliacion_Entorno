package com.codurance.training.tasks.application;

import com.codurance.training.tasks.domain.CreationDate;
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

public final class DeleteTaskTest {

    private final TaskRepository repository = new InMemoryTaskRepository();
    private final ProjectName project = new ProjectName("Home");
    private final TaskId id = new TaskId("abc");

    @Test
    public void removes_an_existing_task() {
        repository.addProject(project);
        repository.addTask(project, new Task(
                id, new TaskDescription("buy milk"), new CreationDate(LocalDate.of(2026, 12, 4))));

        new DeleteTask(repository).execute(id);

        assertThat(repository.findTask(id).isPresent(), is(false));
    }

    @Test(expected = TaskNotFoundException.class)
    public void fails_when_the_task_does_not_exist() {
        new DeleteTask(repository).execute(id);
    }
}
