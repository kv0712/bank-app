package com.bank.bankapp.service;

import com.bank.bankapp.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// создает данные
@Service
public class UserService {

    private final List<User> users = new ArrayList<>();
    private Long nextId = 3L;

    public UserService() {
        User user1 = new User();
        user1.setId(1L);
        user1.setName("Ivan");
        user1.setEmail("ivan@mail.com");

        User user2 = new User();
        user2.setId(2L);
        user2.setName("Anna");
        user2.setEmail("anna@mail.com");

        users.add(user1);
        users.add(user2);
    }

    public List<User> getAllUsers() {
        return users;
    }

    public User getUserById(Long id) {
        for (User user : users) {
            if (user.getId().equals(id)) {
                return user;
            }
        }
        return null;
    }

    public User getDefaultUser() {
        User user = new User();

        user.setId(1L);
        user.setName("Ivan");
        user.setEmail("ivan@mail.com");

        return user;
    }

    public void addUser(User user) {
        user.setId(nextId);
        nextId++;

        users.add(user);
    }
}