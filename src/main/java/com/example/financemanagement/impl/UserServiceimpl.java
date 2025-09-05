package com.example.financemanagement.impl;

import com.example.financemanagement.dto.UserDTO;
import com.example.financemanagement.entity.User;
import com.example.financemanagement.exceptions.CustomException;
import com.example.financemanagement.repository.UserRepository;
import com.example.financemanagement.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceimpl implements UserService {

private final UserRepository userRepository;
private final ModelMapper modelMapper;

    public UserServiceimpl(UserRepository userRepository, ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
    }

    

    @Override
    public List<UserDTO> GetAllUser() {
        List<User> users=userRepository.findAll();

        return users.stream().map(user->modelMapper
                .map(user, UserDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO createUser(UserDTO userDTO) {
        if (userRepository.findByEmail(userDTO.getEmail())!=null){

            throw new CustomException("emailexist");

        }
        User user = modelMapper.map(userDTO, User.class);
                user=userRepository.save(user);



        return modelMapper.map(user, UserDTO.class);
    }

    @Override
    public UserDTO getUserById(Long userId) {


        User user= (User) userRepository.findById(userId)
                .orElseThrow(()-> new CustomException("User not found with id:" + userId));
        return modelMapper.map(user, UserDTO.class);
    }

    @Override
    public UserDTO updateuser(Long userId, UserDTO userDTO) {
        User user=userRepository.findById(userDTO.getId())
                .orElseThrow(()->new CustomException("User not found with id_:"+ userId));
        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());
        User updatedUser = userRepository.save(user);
        return modelMapper.map(updatedUser, UserDTO.class);
    }

    @Override
    public boolean deleteUser(Long userId) {
        if (!userRepository.existsById(userId)){
            throw new CustomException("User not fonun with id" + userId);

        }
        userRepository.deleteById(userId);


        return true;
    }

    @Override
    public UserDTO authenticateUser(String email, String password) {

        return null;
    }

    @Override
    public UserDTO findAllUsers() {

        return null;
    }
}
