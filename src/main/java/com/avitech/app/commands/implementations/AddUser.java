package com.avitech.app.commands.implementations;

import com.avitech.app.commands.Command;
import com.avitech.app.database.UserRepository;
import com.avitech.app.database.model.User;

import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AddUser implements Command {

    private static final Logger LOGGER = Logger.getLogger(AddUser.class.getName());
    private final User user;

    public AddUser(User user) {
        this.user = Objects.requireNonNull(user);
    }

    @Override
    public void execute(UserRepository repository) {
        LOGGER.log(Level.INFO, "Adding user: {0}", user);
        repository.addUser(user);
    }
    
}
