package com.codurance.training.tasks;

import com.codurance.training.tasks.application.AddProject;
import com.codurance.training.tasks.application.AddTask;
import com.codurance.training.tasks.application.CheckTask;
import com.codurance.training.tasks.application.DeleteTask;
import com.codurance.training.tasks.application.SetDeadline;
import com.codurance.training.tasks.application.TaskGroupQuery;
import com.codurance.training.tasks.application.TodayTasks;
import com.codurance.training.tasks.application.UncheckTask;
import com.codurance.training.tasks.application.ViewByDate;
import com.codurance.training.tasks.application.ViewByDeadline;
import com.codurance.training.tasks.application.ViewByProject;
import com.codurance.training.tasks.domain.TaskRepository;
import com.codurance.training.tasks.infrastructure.console.CommandDispatcher;
import com.codurance.training.tasks.infrastructure.persistence.InMemoryTaskRepository;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.time.Clock;
import java.util.LinkedHashMap;
import java.util.Map;

public final class TaskList {

    private static final String QUIT = "quit";

    private final BufferedReader in;
    private final PrintWriter out;
    private final CommandDispatcher dispatcher;

    public static void main(String[] args) throws Exception {
        new TaskList().run();
    }

    public TaskList() {
        this(new BufferedReader(new InputStreamReader(System.in)), new PrintWriter(System.out));
    }

    public TaskList(BufferedReader in, PrintWriter out) {
        this(in, out, Clock.systemDefaultZone());
    }

    public TaskList(BufferedReader in, PrintWriter out, Clock clock) {
        this.in = in;
        this.out = out;
        TaskRepository repository = new InMemoryTaskRepository();
        this.dispatcher = new CommandDispatcher(out,
                new AddProject(repository),
                new AddTask(repository, clock),
                new CheckTask(repository),
                new UncheckTask(repository),
                new SetDeadline(repository),
                new TodayTasks(repository, clock),
                new DeleteTask(repository),
                views(repository));
    }

    private static Map<String, TaskGroupQuery> views(TaskRepository repository) {
        Map<String, TaskGroupQuery> views = new LinkedHashMap<>();
        views.put("project", new ViewByProject(repository));
        views.put("date", new ViewByDate(repository));
        views.put("deadline", new ViewByDeadline(repository));
        return views;
    }

    public void run() {
        while (true) {
            out.print("> ");
            out.flush();
            String command;
            try {
                command = in.readLine();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            if (command.equals(QUIT)) {
                break;
            }
            dispatcher.execute(command);
        }
    }
}
