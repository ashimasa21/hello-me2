package com.example.hellome;

public interface UserRepository {
    User findById(String id);
    void save(User user);
}
