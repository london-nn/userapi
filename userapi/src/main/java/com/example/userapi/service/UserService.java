package com.example.userapi.service;

import com.example.userapi.shared.dto.UserDTO;

import java.util.List;

public interface UserService{
    UserDTO createUser(UserDTO user);
    UserDTO getUser(String email);
    UserDTO getUserByUserId(String userId);
    UserDTO updateUser(String userId , UserDTO user);
    void deleteUser(String userId);
    List<UserDTO> getAllUsers(int page, int limit);
    UserDTO login(String email, String password);

}
