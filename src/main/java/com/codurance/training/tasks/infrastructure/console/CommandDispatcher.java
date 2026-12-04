package com.codurance.training.tasks.infrastructure.console;

import com.codurance.training.tasks.application.AddProject;
import com.codurance.training.tasks.application.AddTask;
import com.codurance.training.tasks.application.CheckTask;
import com.codurance.training.tasks.application.DeleteTask;
import com.codurance.training.tasks.application.SetDeadline;
import com.codurance.training.tasks.application.TaskGroupQuery;
import com.codurance.training.tasks.application.TodayTasks;
import com.codurance.training.tasks.application.UncheckTask;
import com.codurance.training.tasks.application.dto.TaskGroupView;
import com.codurance.training.tasks.application.dto.TaskView;
import com.codurance.training.tasks.domain.Deadline;
import com.codurance.training.tasks.domain.DuplicateTaskIdException;
import com.codurance.training.tasks.domain.InvalidDeadlineException;
import com.codurance.training.tasks.domain.InvalidTaskIdException;
import com.codurance.training.tasks.domain.ProjectName;
import com.codurance.training.tasks.domain.ProjectNotFoundException;
import com.codurance.training.tasks.domain.TaskDescription;
import com.codurance.training.tasks.domain.TaskId;
import com.codurance.training.tasks.domain.TaskNotFoundException;

import java.io.PrintWriter;
import java.util.LinkedHashMap;
import java.util.Map;

public final class CommandDispatcher {

    private final PrintWriter out;
    private final AddProject addProjectUseCase;
    private final AddTask addTaskUseCase;
    private final CheckTask checkTaskUseCase;
    private final UncheckTask uncheckTaskUseCase;
    private final SetDeadline setDeadlineUseCase;
    private final TodayTasks todayTasksUseCase;
    private final DeleteTask deleteTaskUseCase;
    private final Map<String, TaskGroupQuery> views;

    public CommandDispatcher(PrintWriter out,
                             AddProject addProjectUseCase,
                             AddTask addTaskUseCase,
                             CheckTask checkTaskUseCase,
                             UncheckTask uncheckTaskUseCase,
                             SetDeadline setDeadlineUseCase,
                             TodayTasks todayTasksUseCase,
                             DeleteTask deleteTaskUseCase,
                             Map<String, TaskGroupQuery> views) {
        this.out = out;
        this.addProjectUseCase = addProjectUseCase;
        this.addTaskUseCase = addTaskUseCase;
        this.checkTaskUseCase = checkTaskUseCase;
        this.uncheckTaskUseCase = uncheckTaskUseCase;
        this.setDeadlineUseCase = setDeadlineUseCase;
        this.todayTasksUseCase = todayTasksUseCase;
        this.deleteTaskUseCase = deleteTaskUseCase;
        this.views = new LinkedHashMap<>(views);
    }

    public void execute(String commandLine) {
        String[] commandRest = commandLine.split(" ", 2);
        String command = commandRest[0];
        switch (command) {
            case "view":
                if (commandRest.length < 2) {
                    error(command);
                } else {
                    view(commandRest[1]);
                }
                break;
            case "add":
                add(commandRest[1]);
                break;
            case "check":
                check(commandRest[1]);
                break;
            case "uncheck":
                uncheck(commandRest[1]);
                break;
            case "deadline":
                deadline(commandRest[1]);
                break;
            case "today":
                today();
                break;
            case "delete":
                delete(commandRest[1]);
                break;
            case "help":
                help();
                break;
            default:
                error(command);
                break;
        }
    }

    private void view(String commandLine) {
        String[] byType = commandLine.split(" ", 2);
        if (!byType[0].equals("by") || byType.length < 2) {
            error("view " + commandLine);
            return;
        }
        TaskGroupQuery query = views.get(byType[1]);
        if (query == null) {
            error("view " + commandLine);
            return;
        }
        for (TaskGroupView group : query.execute()) {
            out.println(group.title());
            for (TaskView task : group.tasks()) {
                out.printf("    [%c] %s: %s%n", task.done() ? 'x' : ' ', task.id(), task.description());
            }
            out.println();
        }
    }

    private void add(String commandLine) {
        String[] subcommandRest = commandLine.split(" ", 2);
        String subcommand = subcommandRest[0];
        if (subcommand.equals("project")) {
            addProject(subcommandRest[1]);
        } else if (subcommand.equals("task")) {
            String[] projectIdDescription = subcommandRest[1].split(" ", 3);
            addTask(projectIdDescription[0], projectIdDescription[1], projectIdDescription[2]);
        }
    }

    private void addProject(String name) {
        addProjectUseCase.execute(new ProjectName(name));
    }

    private void addTask(String projectName, String idString, String description) {
        try {
            addTaskUseCase.execute(
                    new ProjectName(projectName), new TaskId(idString), new TaskDescription(description));
        } catch (ProjectNotFoundException e) {
            out.printf("Could not find a project with the name \"%s\".", projectName);
            out.println();
        } catch (InvalidTaskIdException e) {
            out.printf("The ID \"%s\" is not valid.", idString);
            out.println();
        } catch (DuplicateTaskIdException e) {
            out.printf("A task with an ID of %s already exists.", idString);
            out.println();
        }
    }

    private void check(String idString) {
        setDone(idString, true);
    }

    private void uncheck(String idString) {
        setDone(idString, false);
    }

    private void setDone(String idString, boolean done) {
        try {
            TaskId id = new TaskId(idString);
            if (done) {
                checkTaskUseCase.execute(id);
            } else {
                uncheckTaskUseCase.execute(id);
            }
        } catch (TaskNotFoundException e) {
            out.printf("Could not find a task with an ID of %s.", idString);
            out.println();
        } catch (InvalidTaskIdException e) {
            out.printf("The ID \"%s\" is not valid.", idString);
            out.println();
        }
    }

    private void deadline(String commandLine) {
        String[] idDate = commandLine.split(" ", 2);
        String idString = idDate[0];
        String dateString = idDate[1];
        try {
            setDeadlineUseCase.execute(new TaskId(idString), new Deadline(dateString));
        } catch (TaskNotFoundException e) {
            out.printf("Could not find a task with an ID of %s.", idString);
            out.println();
        } catch (InvalidTaskIdException e) {
            out.printf("The ID \"%s\" is not valid.", idString);
            out.println();
        } catch (InvalidDeadlineException e) {
            out.printf("The date \"%s\" is not valid.", dateString);
            out.println();
        }
    }

    private void today() {
        for (TaskView task : todayTasksUseCase.execute()) {
            out.printf("    [%c] %s: %s%n", task.done() ? 'x' : ' ', task.id(), task.description());
        }
    }

    private void delete(String idString) {
        try {
            deleteTaskUseCase.execute(new TaskId(idString));
        } catch (TaskNotFoundException e) {
            out.printf("Could not find a task with an ID of %s.", idString);
            out.println();
        } catch (InvalidTaskIdException e) {
            out.printf("The ID \"%s\" is not valid.", idString);
            out.println();
        }
    }

    private void help() {
        out.println("Commands:");
        out.println("  view by project");
        out.println("  view by date");
        out.println("  view by deadline");
        out.println("  add project <project name>");
        out.println("  add task <project name> <task ID> <task description>");
        out.println("  check <task ID>");
        out.println("  uncheck <task ID>");
        out.println("  deadline <task ID> <date>");
        out.println("  today");
        out.println("  delete <task ID>");
        out.println();
    }

    private void error(String command) {
        out.printf("I don't know what the command \"%s\" is.", command);
        out.println();
    }
}
