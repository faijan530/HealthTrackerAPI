package com.healthtracker.service;
import com.healthtracker.model.User;

import java.util.List;

public interface UserService {
    User createUser(User user);
    List<User> getAllUsers();
}

