package com.example.gamesite.controller;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.gamesite.entity.User;
import com.example.gamesite.repository.UserRepository;

@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder;

    public AuthController(UserRepository ur, BCryptPasswordEncoder enc) {
        this.userRepository = ur;
        this.encoder = enc;
    }

    @GetMapping("/login")
    public String login() { 
        return "login"; 
    }

    @GetMapping("/signup")
    public String signupForm(Model m) {
        m.addAttribute("user", new User());
        return "signup";
    }

    @PostMapping("/signup")
    public String signup(@ModelAttribute User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        user.setRole("ROLE_USER");  // 権限を明示
        user.setEnabled(true);       // 有効化
        userRepository.save(user);
        return "redirect:/login?registered";
    }
}
