package com.ecom.ShopNexus.user.service;

import com.ecom.ShopNexus.user.dto.UserRequest;
import com.ecom.ShopNexus.user.dto.UserResponse;
import org.springframework.stereotype.Service;

import java.util.List;


public interface UserService {
    UserResponse createUser(UserRequest request);

    List<UserResponse> getAllUsers();

    UserResponse getUserById(Long id);

    void deleteUserById(Long id);
}

