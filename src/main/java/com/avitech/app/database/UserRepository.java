package com.avitech.app.database;

import com.avitech.app.database.model.User;

import java.util.List;

public interface UserRepository {
    void addUser(User user);

    List<User> findAll();

    void deleteAll();
}
