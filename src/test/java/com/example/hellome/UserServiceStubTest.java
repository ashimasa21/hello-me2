package com.example.hellome;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserServiceStubTest {

    // A simple stub implementation: returns a fixed user for id "1"
    static class StubUserRepository implements UserRepository {
        private User saved;

        @Override
        public User findById(String id) {
            if ("1".equals(id)) return new User("1", "Alice");
            return null;
        }

        @Override
        public void save(User user) {
            this.saved = user;
        }

        public User getSaved() { return saved; }
    }

    @Test
    public void getWelcomeMessage_withExistingUser_returnsGreeting() {
        StubUserRepository stub = new StubUserRepository();
        UserService service = new UserService(stub);

        String msg = service.getWelcomeMessage("1");
        assertEquals("Welcome, Alice", msg);
    }

    @Test
    public void registerUser_savesUser() {
        StubUserRepository stub = new StubUserRepository();
        UserService service = new UserService(stub);

        service.registerUser("2", "Bob");
        User saved = stub.getSaved();
        assertEquals("2", saved.getId());
        assertEquals("Bob", saved.getName());
    }
}
