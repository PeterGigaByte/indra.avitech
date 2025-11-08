package com.avitech.app.commands.implementations;

import com.avitech.app.commands.Command;
import com.avitech.app.database.UserRepository;

import java.util.logging.Logger;

public class DeleteAllUsers implements Command {

    private static final Logger LOGGER = Logger.getLogger(DeleteAllUsers.class.getName());

    @Override
    public void execute(UserRepository repository) {
        LOGGER.info("Deleting all users.");
        repository.deleteAll();
    }

}
