package com.example.financemanagement.controller;

import com.example.financemanagement.dto.UserDTO;
import com.example.financemanagement.entity.User;
import com.example.financemanagement.repository.UserRepository;
import com.example.financemanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

//petieicon de mapeo
@Controller

public class UserController  {
    //dependencias que
    @Autowired
    private UserRepository userRepository;
     private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;

    }

    //endponint to get all user
    //@GetMaping

    @GetMapping("/api/users/all")
    public ResponseEntity<List<UserDTO>> getAllUsers(){
        List<UserDTO> users=userService.GetAllUser();
        return ResponseEntity.ok(users);

    }
    //enpo nint to create a new user
@PostMapping("/api/users/create")
    public ResponseEntity<UserDTO>createUser(@RequestBody UserDTO userDTO){
        userService.createUser(userDTO);
        return  ResponseEntity.ok(userDTO);

    }
    //Vistas tyhmleft
    @GetMapping("/users")
    public String  listUsersView(Model model){
        model.addAttribute("users", userService.GetAllUser());


        return "users/list";
    }

    @GetMapping("/users/new")
    public  String ShowCreateForm(Model model){
        model.addAttribute("userDTO", new UserDTO());
        return "users/form";


    }
    @PostMapping("/users/create")
    public String saveUserView(@Validated @ModelAttribute("userDTO") UserDTO userDTO, BindingResult result , RedirectAttributes redirect){
        if (result.hasErrors()){
            return  "users/form";

        }

    userService.createUser(userDTO);
        redirect.addFlashAttribute("success", "usuarioCreado");
        return "redirect:/users";
    }


    @GetMapping("user/index")
    public String index(Model model, Authentication authentication) {
        String email = authentication.getName();
        User usuario = userRepository.findByEmail(email);

        model.addAttribute("usuario", usuario);
        return "Users/index";
    }



}
