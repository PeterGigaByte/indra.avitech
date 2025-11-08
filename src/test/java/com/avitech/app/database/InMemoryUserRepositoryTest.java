package com.avitech.app.database;

import com.avitech.app.database.implementations.InMemoryUserRepository;
import com.avitech.app.database.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryUserRepositoryTest {

    private UserRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryUserRepository();
    }

    @Test
    @DisplayName("Add and findAll should return all users in insertion order")
    void addAndFindAllShouldReturnUsers() {
        repository.addUser(new User(1L, "a1", "Robert"));
        repository.addUser(new User(2L, "a2", "Martin"));

        List<User> users = repository.findAll();

        assertEquals(2, users.size(), "Repository should contain 2 users");
        assertEquals("Robert", users.get(0).userName());
        assertEquals("Martin", users.get(1).userName());
    }

    @Test
    @DisplayName("deleteAll should remove all users")
    void deleteAllShouldRemoveUsers() {
        repository.addUser(new User(1L, "a1", "Robert"));
        repository.addUser(new User(2L, "a2", "Martin"));

        repository.deleteAll();
        List<User> users = repository.findAll();

        assertTrue(users.isEmpty(), "All users should be deleted");
    }

    @Test
    @DisplayName("findAll on empty repository should return empty list")
    void findAllOnEmptyRepoShouldReturnEmptyList() {
        List<User> users = repository.findAll();
        assertNotNull(users, "Returned list should not be null");
        assertTrue(users.isEmpty(), "No users expected in empty repository");
    }
}
