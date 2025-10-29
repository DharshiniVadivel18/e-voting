package com.example.evoting.controller;

import com.example.evoting.model.Election;
import com.example.evoting.model.Party;
import com.example.evoting.service.ElectionService;
import com.example.evoting.service.PartyService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/parties")
public class AdminPartyController {

    @Autowired
    private PartyService partyService;

    @Autowired
    private ElectionService electionService;

    @GetMapping("/list")
    public String viewPartiesList(HttpSession session, Model model) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("ADMIN")) {
            return "redirect:/";
        }

        model.addAttribute("listParties", partyService.getAllParties());
        model.addAttribute("listElections", electionService.getAllElections());
        return "admin_parties_list";
    }

    @GetMapping("/showNewPartyForm")
    public String showNewPartyForm(HttpSession session, Model model) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("ADMIN")) {
            return "redirect:/";
        }

        model.addAttribute("party", new Party());
        model.addAttribute("listElections", electionService.getAllElections());
        return "admin_add_party";
    }

    @PostMapping("/saveParty")
    public String saveParty(@ModelAttribute("party") Party party,
                            @RequestParam Long electionId,
                            HttpSession session) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("ADMIN")) {
            return "redirect:/";
        }

        Election election = electionService.getElectionById(electionId);
        party.setElection(election);
        partyService.saveParty(party);
        return "redirect:/admin/parties/list";
    }

    @GetMapping("/showFormForUpdateParty/{id}")
    public String showFormForUpdate(@PathVariable(value = "id") long id, HttpSession session, Model model) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("ADMIN")) {
            return "redirect:/";
        }

        Party party = partyService.getPartyById(id);
        model.addAttribute("party", party);
        model.addAttribute("listElections", electionService.getAllElections()); // FIXED: Changed getAllParties() to getAllElections()
        return "admin_edit_party";
    }

    @GetMapping("/deleteParty/{id}")
    public String deleteParty(@PathVariable(value = "id") long id, HttpSession session) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("ADMIN")) {
            return "redirect:/";
        }

        partyService.deleteParty(id);
        return "redirect:/admin/parties/list";
    }

    @GetMapping("/byElection/{electionId}")
    public String getPartiesByElection(@PathVariable(value = "electionId") long electionId,
                                       HttpSession session, Model model) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("ADMIN")) {
            return "redirect:/";
        }

        List<Party> parties = partyService.getPartiesByElection(electionId);
        Election election = electionService.getElectionById(electionId);

        model.addAttribute("listParties", parties);
        model.addAttribute("election", election);
        return "admin_parties_by_election";
    }
}