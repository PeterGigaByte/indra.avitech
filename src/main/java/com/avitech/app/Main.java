package com.avitech.app;

import com.avitech.app.commands.implementations.AddUser;
import com.avitech.app.commands.implementations.DeleteAllUsers;
import com.avitech.app.commands.implementations.PrintAllUsers;
import com.avitech.app.database.UserRepository;
import com.avitech.app.database.implementations.InMemoryUserRepository;
import com.avitech.app.database.model.User;
import com.avitech.app.format.ConsoleFormatter;
import com.avitech.app.processor.CommandProcessor;

import java.util.logging.ConsoleHandler;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        configureLogging();
        executeSimpleTest(getCommandProcessor());
    }

    private static void executeSimpleTest(CommandProcessor processor) throws InterruptedException {
        Thread consumerThread = new Thread(processor, "command-consumer");
        consumerThread.start();

        processor.submit(new AddUser(new User(1L, "a1", "Robert")));
        processor.submit(new AddUser(new User(2L, "a2", "Martin")));
        processor.submit(new PrintAllUsers());
        processor.submit(new DeleteAllUsers());
        processor.submit(new PrintAllUsers());

        processor.shutdown();
        consumerThread.join();
    }

    private static void configureLogging() {
        Logger root = Logger.getLogger("");
        root.setLevel(Level.FINE);

        for (Handler h : root.getHandlers()) {
            root.removeHandler(h);
        }

        ConsoleHandler console = new ConsoleHandler();
        console.setLevel(Level.FINE);
        console.setFormatter(new ConsoleFormatter());
        root.addHandler(console);
    }


    private static CommandProcessor getCommandProcessor() {
        UserRepository repository = new InMemoryUserRepository();
        return new CommandProcessor(repository);
    }

}