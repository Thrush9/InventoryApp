package com.application.inventory.service;

import com.application.inventory.entity.UserEntity;
import com.application.inventory.model.User;
import com.application.inventory.model.UserResponse;

public interface UserService {
    UserResponse findAll();

    UserResponse findById(Long id);

    UserResponse save(User user);

    String delete(Long id);

    UserResponse update(Long id, UserEntity updatedUserEntity);
}