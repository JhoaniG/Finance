package com.example.financemanagement.service;

import com.example.financemanagement.dto.UserDTO;

import java.util.List;

public interface UserService {


    List<UserDTO> GetAllUser();
    UserDTO createUser(UserDTO userDTO);
    UserDTO getUserById(Long userId);
    UserDTO updateuser(Long iserId, UserDTO userDTO);

    boolean deleteUser(Long userId);
    UserDTO authenticateUser(String email, String password);
    UserDTO findAllUsers();


}
