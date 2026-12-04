package com.codurance.training.tasks;

import com.codurance.training.tasks.application.AddProject;
import com.codurance.training.tasks.application.AddTask;
import com.codurance.training.tasks.application.CheckTask;
import com.codurance.training.tasks.application.SetDeadline;
import com.codurance.training.tasks.application.ShowTasks;
import com.codurance.training.tasks.application.UncheckTask;
import com.codurance.training.tasks.domain.TaskRepository;
import com.codurance.training.tasks.infrastructure.SequentialIdGenerator;
import com.codurance.training.tasks.infrastructure.console.CommandDispatcher;
import com.codurance.training.tasks.infrastructure.persistence.InMemoryTaskRepository;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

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
        this.in = in;
        this.out = out;
        TaskRepository repository = new InMemoryTaskRepository();
        this.dispatcher = new CommandDispatcher(out,
                new AddProject(repository),
                new AddTask(repository, new SequentialIdGenerator()),
                new CheckTask(repository),
                new UncheckTask(repository),
                new SetDeadline(repository),
                new ShowTasks(repository));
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
