package com.codurance.training.tasks.application;

import com.codurance.training.tasks.application.dto.TaskGroupView;
import com.codurance.training.tasks.domain.CreationDate;
import com.codurance.training.tasks.domain.ProjectName;
import com.codurance.training.tasks.domain.Task;
import com.codurance.training.tasks.domain.TaskDescription;
import com.codurance.training.tasks.domain.TaskId;
import com.codurance.training.tasks.domain.TaskRepository;
import com.codurance.training.tasks.infrastructure.persistence.InMemoryTaskRepository;
import org.junit.Test;

import java.time.LocalDate;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public final class ViewByProjectTest {

    private final TaskRepository repository = new InMemoryTaskRepository();

    @Test
    public void groups_tasks_by_project_including_empty_projects() {
        ProjectName home = new ProjectName("Home");
        ProjectName work = new ProjectName("Work");
        repository.addProject(home);
        repository.addProject(work);
        repository.addTask(home, task("a", "one"));

        List<TaskGroupView> groups = new ViewByProject(repository).execute();

        assertThat(groups.size(), is(2));
        assertThat(groups.get(0).title(), is("Home"));
        assertThat(groups.get(0).tasks().size(), is(1));
        assertThat(groups.get(1).title(), is("Work"));
        assertThat(groups.get(1).tasks().isEmpty(), is(true));
    }

    private Task task(String id, String description) {
        return new Task(
                new TaskId(id), new TaskDescription(description), new CreationDate(LocalDate.of(2026, 12, 4)));
    }
}
