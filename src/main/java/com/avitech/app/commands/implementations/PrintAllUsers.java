package com.avitech.app.commands.implementations;

import com.avitech.app.commands.Command;
import com.avitech.app.database.UserRepository;
import com.avitech.app.database.model.User;

import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PrintAllUsers implements Command {

    private static final Logger LOGGER = Logger.getLogger(PrintAllUsers.class.getName());


    @Override
    public void execute(UserRepository repository) {
        Objects.requireNonNull(repository, "repository must not be null");

        LOGGER.info("Printing all users...");
        List<User> users = repository.findAll();

        if (users.isEmpty()) {
            LOGGER.info("No users in SUSERS.");
            System.out.println("No users in SUSERS.");
        } else {
            if (LOGGER.isLoggable(Level.INFO)) {
                System.out.println("SUSERS content:");
                for (User user : users) {
                    System.out.println("  " + user);
                }
            }

            LOGGER.log(Level.FINE, "Printed {0} users.", users.size());
        }
    }

}
