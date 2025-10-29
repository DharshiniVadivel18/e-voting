package com.example.evoting.controller;

import com.example.evoting.model.User;
import com.example.evoting.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/users")
public class AdminUserController {

    @Autowired
    private UserService userService;

    @GetMapping("")
    public String viewUsersManagement(HttpSession session, Model model) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("ADMIN")) {
            return "redirect:/";
        }

        model.addAttribute("listUsers", userService.getAllUsers());
        return "admin_users_management";
    }

    @GetMapping("/showNewUserForm")
    public String showNewUserForm(HttpSession session, Model model) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("ADMIN")) {
            return "redirect:/";
        }

        model.addAttribute("user", new User());
        return "admin_add_user";
    }

    @PostMapping("/saveUser")
    public String saveUser(@ModelAttribute("user") User user, HttpSession session) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("ADMIN")) {
            return "redirect:/";
        }

        user.setVerified(true); // Admin created users are automatically verified
        userService.saveUser(user);
        return "redirect:/admin/users";
    }

    @GetMapping("/showFormForUpdateUser/{id}")
    public String showFormForUpdate(@PathVariable(value = "id") long id, HttpSession session, Model model) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("ADMIN")) {
            return "redirect:/";
        }

        User user = userService.getUserById(id);
        model.addAttribute("user", user);
        return "admin_edit_user";
    }

    @GetMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable(value = "id") long id, HttpSession session) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("ADMIN")) {
            return "redirect:/";
        }

        userService.deleteUser(id);
        return "redirect:/admin/users";
    }

    @GetMapping("/verify/{id}")
    public String verifyUser(@PathVariable(value = "id") long id, HttpSession session) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("ADMIN")) {
            return "redirect:/";
        }

        User user = userService.getUserById(id);
        if (user != null) {
            user.setVerified(true);
            userService.saveUser(user);
        }
        return "redirect:/admin/users";
    }
}