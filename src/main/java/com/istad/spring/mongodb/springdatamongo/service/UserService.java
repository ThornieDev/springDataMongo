package com.istad.spring.mongodb.springdatamongo.service;

import com.istad.spring.mongodb.springdatamongo.domain.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    List<User> getAllUsers();

    Optional<User> getUserById(String id);

    User createUser(User user);

    User updateUser(String id, User user);

    boolean deleteUser(List<String> id);
}
