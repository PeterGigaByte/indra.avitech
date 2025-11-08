package com.avitech.app.commands;

import com.avitech.app.database.UserRepository;

public interface Command {

    void execute(UserRepository repository);

}
