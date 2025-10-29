package com.example.evoting.controller;

import com.example.evoting.model.Election;
import com.example.evoting.service.ElectionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/elections")
public class AdminElectionController {

    @Autowired
    private ElectionService electionService;

    @GetMapping("")
    public String viewElectionsManagement(HttpSession session, Model model) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("ADMIN")) {
            return "redirect:/";
        }
        return "admin_elections_management";
    }

    @GetMapping("/list")
    public String viewElectionsList(HttpSession session, Model model) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("ADMIN")) {
            return "redirect:/";
        }

        model.addAttribute("listElections", electionService.getAllElections());
        return "admin_elections_list";
    }

    @GetMapping("/showNewElectionForm")
    public String showNewElectionForm(HttpSession session, Model model) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("ADMIN")) {
            return "redirect:/";
        }

        model.addAttribute("election", new Election());
        return "admin_add_election";
    }

    @PostMapping("/saveElection")
    public String saveElection(@ModelAttribute("election") Election election, HttpSession session) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("ADMIN")) {
            return "redirect:/";
        }

        electionService.saveElection(election);
        return "redirect:/admin/elections/list";
    }

    @GetMapping("/showFormForUpdateElection/{id}")
    public String showFormForUpdate(@PathVariable(value = "id") long id, HttpSession session, Model model) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("ADMIN")) {
            return "redirect:/";
        }

        Election election = electionService.getElectionById(id);
        model.addAttribute("election", election);
        return "admin_edit_election";
    }

    @GetMapping("/deleteElection/{id}")
    public String deleteElection(@PathVariable(value = "id") long id, HttpSession session) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("ADMIN")) {
            return "redirect:/";
        }

        electionService.deleteElection(id);
        return "redirect:/admin/elections/list";
    }
}