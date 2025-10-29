package com.example.evoting.controller;

import com.example.evoting.model.User;
import com.example.evoting.model.Election;
import com.example.evoting.service.UserService;
import com.example.evoting.service.ElectionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class HomeController {

    @Autowired
    private UserService userService;

    @Autowired
    private ElectionService electionService;

    @GetMapping("/")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        RedirectAttributes redirectAttributes) {

        User user = userService.authenticate(username, password);

        if (user != null && user.isVerified()) {
            session.setAttribute("user", user);
            session.setAttribute("userId", user.getId());
            session.setAttribute("userRole", user.getRole().toString());

            if (user.getRole() == User.UserRole.ADMIN) {
                return "redirect:/admin/dashboard";
            } else {
                return "redirect:/voter/dashboard";
            }
        } else {
            redirectAttributes.addFlashAttribute("error", "Invalid credentials or account not verified!");
            return "redirect:/";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(HttpSession session, Model model) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("ADMIN")) {
            return "redirect:/";
        }

        electionService.updateElectionStatus();
        model.addAttribute("listElections", electionService.getAllElections());
        return "admin_dashboard";
    }

    @GetMapping("/voter/dashboard")
    public String voterDashboard(HttpSession session, Model model) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("VOTER")) {
            return "redirect:/";
        }

        electionService.updateElectionStatus();
        model.addAttribute("activeElections", electionService.getActiveElections());
        model.addAttribute("completedElections", electionService.getElectionsByStatus(Election.ElectionStatus.COMPLETED)); // FIXED: Removed "Election." prefix
        return "voter_dashboard";
    }
}