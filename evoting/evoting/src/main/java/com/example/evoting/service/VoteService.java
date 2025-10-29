package com.example.evoting.service;

import com.example.evoting.model.Vote;
import com.example.evoting.repository.VoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VoteService {

    @Autowired
    private VoteRepository voteRepository;

    public List<Vote> getAllVotes() {
        return voteRepository.findAll();
    }

    public void saveVote(Vote vote) {
        voteRepository.save(vote);
    }

    public Vote getVoteById(Long id) {
        return voteRepository.findById(id).orElse(null);
    }

    public boolean hasUserVoted(Long voterId, Long electionId) {
        return voteRepository.existsByVoterIdAndElectionId(voterId, electionId);
    }

    public int getTotalVotesByElection(Long electionId) {
        return voteRepository.countByElectionId(electionId);
    }

    public int getVotesByParty(Long partyId) {
        return voteRepository.countByPartyId(partyId);
    }
}