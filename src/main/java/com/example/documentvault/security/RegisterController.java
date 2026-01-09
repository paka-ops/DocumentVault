package com.example.documentvault.security;

import com.example.documentvault.models.User;
import com.example.documentvault.services.UserService;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/signUp")
public class RegisterController {
    private final UserService userService;
    private final PasswordEncoder encoder;
    public RegisterController(UserService userService, PasswordEncoder encoder){
        this.userService= userService;
        this.encoder = encoder;
    }
    @ModelAttribute("user")
    public User getUser(){
        return new User();
    }
    @GetMapping
    public String getRegisterPage(){
        return "inscription";
    }
    @PostMapping
    public String processRegister(@Valid User user, Errors errors, Model model){
        if(errors.hasErrors()){
            return "inscription";
        };
        try {
            userService.saveUser(user, encoder);
        }catch(Exception e){
            return "500";
        }

        return "redirect:/login";
    }
}
