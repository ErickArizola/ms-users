package com.ecommerce.demo.service;

import java.util.List;
import java.util.Optional;

import com.ecommerce.demo.dto.ApiResponse;
import com.ecommerce.demo.dto.LoginRequest;
import com.ecommerce.demo.dto.UserDTO;
import com.ecommerce.demo.model.User;

public interface UserService {

    public ApiResponse<String> login(LoginRequest request);

    public ApiResponse<UserDTO> getUserDetail(String username);

    public Optional<User> findByUsername(String username);

    public User register(User user);

    public ApiResponse<List<UserDTO>> getAll();
    
}
