package com.a2.book_vendor_ecommerce.service;

import java.util.List;
import java.util.Optional;

import com.a2.book_vendor_ecommerce.entity.User;

public interface UserService {
    List<User> getAllUsers();
    Optional<User> getUserById(Long id);
    User saveUser(User user);
    void deleteUser(Long id);
    Optional<User> findByUsername(String username);
}