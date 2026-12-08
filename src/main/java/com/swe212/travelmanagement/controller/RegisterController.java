package com.swe212.travelmanagement.controller;

import com.swe212.travelmanagement.entity.Role;
import com.swe212.travelmanagement.entity.User;
import com.swe212.travelmanagement.repository.RoleRepository;
import com.swe212.travelmanagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Controller
@RequestMapping("/register")
@RequiredArgsConstructor
public class RegisterController {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @GetMapping
    public String showForm() {
        return "register";
    }

    @PostMapping
    public String register(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            Model model) {

        List<String> errors = new ArrayList<>();

        String trimmedUsername = (username == null) ? "" : username.trim();
        String trimmedPassword = (password == null) ? "" : password;
        String trimmedConfirm = (confirmPassword == null) ? "" : confirmPassword;

        if (trimmedUsername.isEmpty()) {
            errors.add("Username is required.");
        } else if (trimmedUsername.length() < 3) {
            errors.add("Username must be at least 3 characters.");
        } else if (trimmedUsername.length() > 50) {
            errors.add("Username must be at most 50 characters.");
        } else if (userRepository.findByUsername(trimmedUsername).isPresent()) {
            errors.add("Username is already taken.");
        }

        if (trimmedPassword.isEmpty()) {
            errors.add("Password is required.");
        } else if (trimmedPassword.length() < 6) {
            errors.add("Password must be at least 6 characters.");
        }

        if (trimmedConfirm.isEmpty()) {
            errors.add("Please confirm your password.");
        } else if (!trimmedPassword.equals(trimmedConfirm)) {
            errors.add("Passwords do not match.");
        }

        if (!errors.isEmpty()) {
            model.addAttribute("errors", errors);
            model.addAttribute("username", trimmedUsername);
            return "register";
        }

        Role userRole = roleRepository.findByName("USER")
                .orElseThrow(() -> new IllegalStateException("USER role not found"));

        User newUser = new User();
        newUser.setUsername(trimmedUsername);
        newUser.setPassword(passwordEncoder.encode(trimmedPassword));
        newUser.setRoles(Set.of(userRole));
        userRepository.save(newUser);

        return "redirect:/login?registered";
    }
}
