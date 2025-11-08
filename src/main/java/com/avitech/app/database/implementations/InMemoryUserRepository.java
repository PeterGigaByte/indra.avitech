package com.avitech.app.database.implementations;

import com.avitech.app.database.UserRepository;
import com.avitech.app.database.model.User;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

public class InMemoryUserRepository implements UserRepository {

    private static final Logger LOGGER = Logger.getLogger(InMemoryUserRepository.class.getName());

    private final Map<Long, User> storage = new ConcurrentHashMap<>();

    @Override
    public void addUser(User user) {
        Objects.requireNonNull(user, "User must not be null !");
        storage.put(user.userId(), user);
        LOGGER.log(Level.FINE, "Added user: {0}", user);
    }

    @Override
    public List<User> findAll() {
        List<User> users = storage.values()
                .stream()
                .sorted(Comparator.comparingLong(User::userId))
                .toList();
        LOGGER.log(Level.FINE, "Returning {0} users from repository.", users.size());
        return users;
    }

    @Override
    public void deleteAll() {
        int size = storage.size();
        storage.clear();
        LOGGER.log(Level.FINE, "Deleted all users (count={0})", size);
    }
}
