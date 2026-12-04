package com.codurance.training.tasks.application;

import com.codurance.training.tasks.application.dto.TaskGroupView;
import com.codurance.training.tasks.application.dto.TaskView;
import com.codurance.training.tasks.domain.CreationDate;
import com.codurance.training.tasks.domain.ProjectName;
import com.codurance.training.tasks.domain.Task;
import com.codurance.training.tasks.domain.TaskDescription;
import com.codurance.training.tasks.domain.TaskId;
import com.codurance.training.tasks.domain.TaskRepository;
import com.codurance.training.tasks.infrastructure.persistence.InMemoryTaskRepository;
import org.junit.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.is;

public final class ViewByDateTest {

    private final TaskRepository repository = new InMemoryTaskRepository();

    @Test
    public void groups_tasks_by_creation_date_in_chronological_order() {
        ProjectName home = new ProjectName("Home");
        repository.addProject(home);
        repository.addTask(home, task("a", LocalDate.of(2026, 12, 4)));
        repository.addTask(home, task("b", LocalDate.of(2026, 12, 3)));
        repository.addTask(home, task("c", LocalDate.of(2026, 12, 4)));

        List<TaskGroupView> groups = new ViewByDate(repository).execute();

        assertThat(groups.size(), is(2));
        assertThat(groups.get(0).title(), is("2026-12-03"));
        assertThat(ids(groups.get(0)), contains("b"));
        assertThat(groups.get(1).title(), is("2026-12-04"));
        assertThat(ids(groups.get(1)), contains("a", "c"));
    }

    private Task task(String id, LocalDate createdOn) {
        return new Task(new TaskId(id), new TaskDescription(id), new CreationDate(createdOn));
    }

    private List<String> ids(TaskGroupView group) {
        List<String> ids = new ArrayList<>();
        for (TaskView task : group.tasks()) {
            ids.add(task.id());
        }
        return ids;
    }
}
