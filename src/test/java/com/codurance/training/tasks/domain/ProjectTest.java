package com.codurance.training.tasks.domain;

import org.junit.Test;

import java.time.LocalDate;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public final class ProjectTest {

    private static final ProjectName NAME = new ProjectName("Home");
    private static final TaskId ID = new TaskId("abc");
    private static final Task TASK = new Task(
            ID, new TaskDescription("buy milk"), new CreationDate(LocalDate.of(2026, 12, 4)));

    @Test
    public void adds_a_task_without_mutating_the_original_project() {
        Project project = new Project(NAME);

        Project updated = project.add(TASK);

        assertThat(updated.find(ID).isPresent(), is(true));
        assertThat(project.find(ID).isPresent(), is(false));
    }

    @Test
    public void removes_a_task_without_mutating_the_original_project() {
        Project project = new Project(NAME).add(TASK);

        Project updated = project.remove(ID);

        assertThat(updated.find(ID).isPresent(), is(false));
        assertThat(project.find(ID).isPresent(), is(true));
    }
}
