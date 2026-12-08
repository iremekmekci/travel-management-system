package com.swe212.travelmanagement.controller;

import com.swe212.travelmanagement.entity.User;
import com.swe212.travelmanagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/admin/users")
@RequiredArgsConstructor
public class AdminUserController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @GetMapping
    public String list(Model model) {
        List<User> allUsers = userRepository.findAll();
        List<User> regularUsers = new ArrayList<>();
        for (User u : allUsers) {
            boolean isAdmin = u.getRoles().stream()
                    .anyMatch(r -> "ADMIN".equals(r.getName()));
            if (!isAdmin) {
                regularUsers.add(u);
            }
        }
        model.addAttribute("users", regularUsers);
        return "admin/users/list";
    }

    @GetMapping("/{id}/password")
    public String passwordForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        User user = userRepository.findById(id).orElse(null);
        if (user == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "User not found.");
            return "redirect:/admin/users";
        }
        boolean isAdmin = user.getRoles().stream()
                .anyMatch(r -> "ADMIN".equals(r.getName()));
        if (isAdmin) {
            redirectAttributes.addFlashAttribute("errorMessage", "Cannot change password of an admin user.");
            return "redirect:/admin/users";
        }
        model.addAttribute("user", user);
        return "admin/users/password";
    }

    @PostMapping("/{id}/password")
    public String changePassword(
            @PathVariable Long id,
            @RequestParam String newPassword,
            @RequestParam String confirmPassword,
            Model model,
            RedirectAttributes redirectAttributes) {

        User user = userRepository.findById(id).orElse(null);
        if (user == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "User not found.");
            return "redirect:/admin/users";
        }
        boolean isAdmin = user.getRoles().stream()
                .anyMatch(r -> "ADMIN".equals(r.getName()));
        if (isAdmin) {
            redirectAttributes.addFlashAttribute("errorMessage", "Cannot change password of an admin user.");
            return "redirect:/admin/users";
        }

        List<String> errors = new ArrayList<>();

        if (newPassword == null || newPassword.isEmpty()) {
            errors.add("New password is required.");
        } else if (newPassword.length() < 6) {
            errors.add("Password must be at least 6 characters.");
        }

        if (confirmPassword == null || confirmPassword.isEmpty()) {
            errors.add("Please confirm the new password.");
        } else if (!newPassword.equals(confirmPassword)) {
            errors.add("Passwords do not match.");
        }

        if (!errors.isEmpty()) {
            model.addAttribute("errors", errors);
            model.addAttribute("user", user);
            return "admin/users/password";
        }

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        redirectAttributes.addFlashAttribute("successMessage", "Password updated successfully for user: " + user.getUsername());
        return "redirect:/admin/users";
    }
}
