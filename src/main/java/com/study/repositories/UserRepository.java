package com.study.repositories;

import com.study.models.User;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class UserRepository {
    private final Map<Long, User> users = new HashMap<>();
    private Long counter = 1L;
    public Optional<User> findByEmail(String email) {
        return users.values().stream().filter(u -> u.getEmail().equals(email)).findFirst();
    }
    public User save(User user) {
        if(user.getId() == null) {
            user.setId(counter++);
        }
        users.put(user.getId(), user);
        return user;
    }
}
