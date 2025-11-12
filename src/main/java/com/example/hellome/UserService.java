package com.example.hellome;

public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public String getWelcomeMessage(String id) {
        User user = repository.findById(id);
        if (user == null) return "User not found";
        return "Welcome, " + user.getName();
    }

    public void registerUser(String id, String name) {
        User user = new User(id, name);
        repository.save(user);
    }
}
