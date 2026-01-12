package com.ecom.ShopNexus.user.service;

import com.ecom.ShopNexus.common.exception.ResourceNotFoundException;
import com.ecom.ShopNexus.security.config.entity.enums.Roles;
import com.ecom.ShopNexus.security.config.util.JWTUtil;
import com.ecom.ShopNexus.user.dto.UserRequest;
import com.ecom.ShopNexus.user.dto.UserResponse;
import com.ecom.ShopNexus.user.entity.Users;
import com.ecom.ShopNexus.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;


    @Override
    public UserResponse createUser(UserRequest request) {
        Users user = new Users();
        user.setUserName(request.getUsername());
        user.setRole(Roles.USER);
        user.setPassword(request.getPassword());

        userRepository.save(user);

        return new UserResponse(user.getId(),user.getUsername(),user.getRole());
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private UserResponse mapToResponse(Users user) {
        return new UserResponse(user.getId(),user.getUsername(),user.getRole());
    }

    @Override
    public UserResponse getUserById(Long id) {
        Users user=userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User Not Found with Id: "+id));
        return mapToResponse(user);
    }

    @Override
    public void deleteUserById(Long id) {
         userRepository.deleteById(id);
    }
}
