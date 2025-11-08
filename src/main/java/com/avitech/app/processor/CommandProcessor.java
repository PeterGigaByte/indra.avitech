package com.avitech.app.processor;

import com.avitech.app.commands.Command;
import com.avitech.app.database.UserRepository;
import com.avitech.app.exceptions.CommandSubmissionException;

import java.util.Objects;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class CommandProcessor implements Runnable {

    private final BlockingQueue<Command> queue;
    private final UserRepository repository;
    private volatile boolean running = true;

    public CommandProcessor(UserRepository repository) {
        this(repository, new LinkedBlockingQueue<>());
    }

    public CommandProcessor(UserRepository repository, BlockingQueue<Command> queue) {
        this.repository = Objects.requireNonNull(repository);
        this.queue = Objects.requireNonNull(queue);
    }

    public void submit(Command command) {
        Objects.requireNonNull(command);
        if (!running) {
            throw new IllegalStateException("Processor has been shut down.");
        }
        try {
            queue.put(command);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new CommandSubmissionException("Interrupted while submitting command", e);
        }
    }

    public void shutdown() {
        running = false;
    }

    @Override
    public void run() {
        try {
            while (running || !queue.isEmpty()) {
                Command command = queue.poll(500, TimeUnit.MILLISECONDS);
                if (command != null) {
                    command.execute(repository);
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}
