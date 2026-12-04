package com.codurance.training.tasks;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

import org.junit.Test;

import static java.lang.System.lineSeparator;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public final class ApplicationTest {

    private static final String NL = lineSeparator();

    @Test
    public void quits_when_command_is_quit() {
        assertThat(run(), is("> "));
    }

    @Test
    public void shows_nothing_when_there_are_no_projects() {
        assertThat(run("view by project"), is("> > "));
    }

    @Test
    public void adds_a_project_and_shows_it() {
        assertThat(run("add project Home", "view by project"),
                is("> > Home" + NL + NL + "> "));
    }

    @Test
    public void adds_a_task_to_a_project() {
        assertThat(run("add project Home", "add task Home 1 buy milk", "view by project"),
                is("> > > Home" + NL + "    [ ] 1: buy milk" + NL + NL + "> "));
    }

    @Test
    public void cannot_add_a_task_to_an_unknown_project() {
        assertThat(run("add task Home 1 buy milk"),
                is("> Could not find a project with the name \"Home\"." + NL + "> "));
    }

    @Test
    public void checks_a_task() {
        assertThat(run("add project Home", "add task Home 1 buy milk", "check 1", "view by project"),
                is("> > > > Home" + NL + "    [x] 1: buy milk" + NL + NL + "> "));
    }

    @Test
    public void unchecks_a_task() {
        assertThat(run("add project Home", "add task Home 1 buy milk", "check 1", "uncheck 1", "view by project"),
                is("> > > > > Home" + NL + "    [ ] 1: buy milk" + NL + NL + "> "));
    }

    @Test
    public void cannot_check_an_unknown_task() {
        assertThat(run("check 99"),
                is("> Could not find a task with an ID of 99." + NL + "> "));
    }

    @Test
    public void reports_an_unknown_command() {
        assertThat(run("foo"),
                is("> I don't know what the command \"foo\" is." + NL + "> "));
    }

    @Test
    public void shows_the_help() {
        assertThat(run("help"),
                is("> Commands:" + NL
                        + "  view by project" + NL
                        + "  view by date" + NL
                        + "  view by deadline" + NL
                        + "  add project <project name>" + NL
                        + "  add task <project name> <task ID> <task description>" + NL
                        + "  check <task ID>" + NL
                        + "  uncheck <task ID>" + NL
                        + "  deadline <task ID> <date>" + NL
                        + "  today" + NL
                        + "  delete <task ID>" + NL
                        + NL
                        + "> "));
    }

    @Test
    public void assigns_a_deadline_to_an_existing_task() {
        assertThat(run("add project Home", "add task Home 1 buy milk", "deadline 1 2026-12-04"),
                is("> > > > "));
    }

    @Test
    public void cannot_assign_a_deadline_to_an_unknown_task() {
        assertThat(run("deadline 99 2026-12-04"),
                is("> Could not find a task with an ID of 99." + NL + "> "));
    }

    @Test
    public void reports_an_invalid_deadline() {
        assertThat(run("add project Home", "add task Home 1 buy milk", "deadline 1 04/12/2026"),
                is("> > > The date \"04/12/2026\" is not valid." + NL + "> "));
    }

    @Test
    public void shows_only_pending_tasks_due_today() {
        assertThat(runAt("2026-12-04T10:00:00Z",
                "add project Home",
                "add task Home 1 one",
                "add task Home 2 two",
                "deadline 1 2026-12-04",
                "deadline 2 2026-12-05",
                "today"),
                is("> > > > > >     [ ] 1: one" + NL + "> "));
    }

    @Test
    public void does_not_show_done_tasks_due_today() {
        assertThat(runAt("2026-12-04T10:00:00Z",
                "add project Home",
                "add task Home 1 one",
                "deadline 1 2026-12-04",
                "check 1",
                "today"),
                is("> > > > > > "));
    }

    @Test
    public void adds_a_task_with_a_custom_alphanumeric_id() {
        assertThat(run("add project Home", "add task Home abc123 buy milk", "view by project"),
                is("> > > Home" + NL + "    [ ] abc123: buy milk" + NL + NL + "> "));
    }

    @Test
    public void rejects_a_duplicate_id() {
        assertThat(run("add project Home", "add task Home abc one", "add task Home abc two"),
                is("> > > A task with an ID of abc already exists." + NL + "> "));
    }

    @Test
    public void rejects_an_id_with_special_characters() {
        assertThat(run("add project Home", "add task Home a-b one"),
                is("> > The ID \"a-b\" is not valid." + NL + "> "));
    }

    @Test
    public void checks_a_task_by_its_custom_id() {
        assertThat(run("add project Home", "add task Home abc buy milk", "check abc", "view by project"),
                is("> > > > Home" + NL + "    [x] abc: buy milk" + NL + NL + "> "));
    }

    @Test
    public void deletes_a_task_permanently() {
        assertThat(run("add project Home", "add task Home abc buy milk", "delete abc", "view by project"),
                is("> > > > Home" + NL + NL + "> "));
    }

    @Test
    public void cannot_delete_an_unknown_task() {
        assertThat(run("delete 99"),
                is("> Could not find a task with an ID of 99." + NL + "> "));
    }

    @Test
    public void rejects_deleting_with_an_invalid_id() {
        assertThat(run("delete a-b"),
                is("> The ID \"a-b\" is not valid." + NL + "> "));
    }

    @Test
    public void views_tasks_by_creation_date() {
        assertThat(runAt("2026-12-04T10:00:00Z",
                "add project Home",
                "add task Home 1 one",
                "add task Home 2 two",
                "view by date"),
                is("> > > > 2026-12-04" + NL
                        + "    [ ] 1: one" + NL
                        + "    [ ] 2: two" + NL
                        + NL
                        + "> "));
    }

    @Test
    public void views_tasks_by_deadline() {
        assertThat(runAt("2026-12-04T10:00:00Z",
                "add project Home",
                "add task Home 1 one",
                "add task Home 2 two",
                "add task Home 3 three",
                "deadline 1 2026-12-04",
                "deadline 2 2026-12-05",
                "view by deadline"),
                is("> > > > > > > 2026-12-04" + NL
                        + "    [ ] 1: one" + NL + NL
                        + "2026-12-05" + NL
                        + "    [ ] 2: two" + NL + NL
                        + "No deadline" + NL
                        + "    [ ] 3: three" + NL + NL
                        + "> "));
    }

    @Test
    public void reports_an_unknown_view() {
        assertThat(run("view by foo"),
                is("> I don't know what the command \"view by foo\" is." + NL + "> "));
    }

    @Test
    public void adding_an_existing_project_replaces_its_tasks() {
        assertThat(run("add project Home", "add task Home 1 buy milk", "add project Home", "view by project"),
                is("> > > > Home" + NL + NL + "> "));
    }

    private String run(String... lines) {
        return runWith(Clock.systemDefaultZone(), lines);
    }

    private String runAt(String instant, String... lines) {
        return runWith(Clock.fixed(Instant.parse(instant), ZoneOffset.UTC), lines);
    }

    private String runWith(Clock clock, String... lines) {
        StringBuilder input = new StringBuilder();
        for (String line : lines) {
            input.append(line).append(NL);
        }
        input.append("quit").append(NL);

        ByteArrayInputStream inputStream = new ByteArrayInputStream(
                input.toString().getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintWriter out = new PrintWriter(outputStream, true);

        TaskList taskList = new TaskList(
                new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8)), out, clock);
        taskList.run();
        out.flush();

        return new String(outputStream.toByteArray(), StandardCharsets.UTF_8);
    }
}
