package com.codurance.training.tasks.application;

import com.codurance.training.tasks.application.dto.TaskGroupView;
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

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.is;

public final class ViewByDeadlineTest {

    private final TaskRepository repository = new InMemoryTaskRepository();

    @Test
    public void groups_tasks_by_deadline_with_undated_tasks_last() {
        ProjectName home = new ProjectName("Home");
        repository.addProject(home);
        repository.addTask(home, taskWithDeadline("a", "2026-12-05"));
        repository.addTask(home, task("b"));
        repository.addTask(home, taskWithDeadline("c", "2026-12-04"));

        List<TaskGroupView> groups = new ViewByDeadline(repository).execute();

        assertThat(groups.size(), is(3));
        assertThat(groups.get(0).title(), is("2026-12-04"));
        assertThat(ids(groups.get(0)), contains("c"));
        assertThat(groups.get(1).title(), is("2026-12-05"));
        assertThat(ids(groups.get(1)), contains("a"));
        assertThat(groups.get(2).title(), is("No deadline"));
        assertThat(ids(groups.get(2)), contains("b"));
    }

    private Task task(String id) {
        return new Task(
                new TaskId(id), new TaskDescription(id), new CreationDate(LocalDate.of(2026, 12, 4)));
    }

    private Task taskWithDeadline(String id, String deadline) {
        Task task = task(id);
        task.assignDeadline(new Deadline(deadline));
        return task;
    }

    private List<String> ids(TaskGroupView group) {
        List<String> ids = new ArrayList<>();
        for (TaskView task : group.tasks()) {
            ids.add(task.id());
        }
        return ids;
    }
}
