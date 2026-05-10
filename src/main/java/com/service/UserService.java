package com.service;

import java.util.List;

import com.dto.UserRequest;
import com.dto.UserResponse;

public interface UserService {

    List<UserResponse> getAllUsers();

    UserResponse getUserByUserId(String userId);

    UserResponse createUser(UserRequest request);

    UserResponse updateUser(String userId, UserRequest request);

    void deleteUser(String userId);
}
