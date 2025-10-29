package com.example.evoting.controller;

import com.example.evoting.model.*;
import com.example.evoting.service.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/voter")
public class VoterVotingController {

    @Autowired
    private ElectionService electionService;

    @Autowired
    private PartyService partyService;

    @Autowired
    private VoteService voteService;

    @Autowired
    private UserService userService;

    @GetMapping("/vote")
    public String showVotePage(HttpSession session, Model model) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("VOTER")) {
            return "redirect:/";
        }

        electionService.updateElectionStatus();
        model.addAttribute("activeElections", electionService.getActiveElections());
        return "voter_vote_elections";
    }

    @GetMapping("/vote/election/{electionId}")
    public String showElectionParties(@PathVariable(value = "electionId") long electionId,
                                      HttpSession session, Model model) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("VOTER")) {
            return "redirect:/";
        }

        Long voterId = (Long) session.getAttribute("userId");
        Election election = electionService.getElectionById(electionId);

        // Check if user has already voted in this election
        if (voteService.hasUserVoted(voterId, electionId)) {
            model.addAttribute("error", "You have already voted in this election!");
            return "voter_error";
        }

        // Check if election is active
        if (election.getStatus() != Election.ElectionStatus.ACTIVE) {
            model.addAttribute("error", "This election is not active for voting!");
            return "voter_error";
        }

        model.addAttribute("election", election);
        model.addAttribute("parties", partyService.getPartiesByElection(electionId));
        return "voter_vote_parties";
    }

    @PostMapping("/castVote")
    public String castVote(@RequestParam Long electionId,
                           @RequestParam Long partyId,
                           HttpSession session,
                           Model model) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("VOTER")) {
            return "redirect:/";
        }

        Long voterId = (Long) session.getAttribute("userId");

        // Check if user has already voted
        if (voteService.hasUserVoted(voterId, electionId)) {
            model.addAttribute("error", "You have already voted in this election!");
            return "voter_error";
        }

        User voter = userService.getUserById(voterId);
        Election election = electionService.getElectionById(electionId);
        Party party = partyService.getPartyById(partyId);

        if (voter == null || election == null || party == null) {
            model.addAttribute("error", "Invalid vote data!");
            return "voter_error";
        }

        // Create and save vote
        Vote vote = new Vote(voter, election, party);
        voteService.saveVote(vote);

        // Update party vote count
        party.setVoteCount(party.getVoteCount() + 1);
        partyService.saveParty(party);

        model.addAttribute("message", "Your vote has been cast successfully for " + party.getName() + "!");
        return "voter_vote_success";
    }

    @GetMapping("/results")
    public String showResultsPage(HttpSession session, Model model) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("VOTER")) {
            return "redirect:/";
        }

        electionService.updateElectionStatus();
        model.addAttribute("completedElections", electionService.getElectionsByStatus(Election.ElectionStatus.COMPLETED)); // FIXED: Removed "Election." prefix
        return "voter_results_elections";
    }

    @GetMapping("/results/election/{electionId}")
    public String showElectionResults(@PathVariable(value = "electionId") long electionId,
                                      HttpSession session, Model model) {
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("VOTER")) {
            return "redirect:/";
        }

        Election election = electionService.getElectionById(electionId);
        if (election == null) {
            model.addAttribute("error", "Election not found!");
            return "voter_error";
        }

        model.addAttribute("election", election);
        model.addAttribute("parties", partyService.getPartiesByElectionOrderByVotes(electionId));
        model.addAttribute("totalVotes", voteService.getTotalVotesByElection(electionId));

        return "voter_election_results";
    }
}