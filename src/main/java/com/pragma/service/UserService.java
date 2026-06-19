package com.pragma.service;

import com.pragma.model.User;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private List<User> users = new ArrayList<>();

    public UserService() {
        users.add(new User("user1", "password1"));
        users.add(new User("user2", "password2"));
    }

    public User findByUsername(String username) {
        return users.stream()
           .filter(user -> user.getUsername().equals(username))
           .findFirst()
           .orElse(null);
    }
}