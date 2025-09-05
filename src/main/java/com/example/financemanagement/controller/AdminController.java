package com.example.financemanagement.controller;


import com.example.financemanagement.entity.User;
import com.example.financemanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private UserRepository userRepository;
    @GetMapping("/index")
    public String index(Model model, Authentication authentication) {
        String email = authentication.getName();
        User usuario = userRepository.findByEmail(email);

        model.addAttribute("usuario", usuario);
        return "Admin/index";
    }
}