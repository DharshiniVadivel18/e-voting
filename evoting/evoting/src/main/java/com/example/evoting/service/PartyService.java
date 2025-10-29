package com.example.evoting.service;

import com.example.evoting.model.Party;
import com.example.evoting.repository.PartyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PartyService {

    @Autowired
    private PartyRepository partyRepository;

    public List<Party> getAllParties() {
        return partyRepository.findAll();
    }

    public void saveParty(Party party) {
        partyRepository.save(party);
    }

    public Party getPartyById(Long id) {
        return partyRepository.findById(id).orElse(null);
    }

    public void deleteParty(Long id) {
        partyRepository.deleteById(id);
    }

    public List<Party> getPartiesByElection(Long electionId) {
        return partyRepository.findByElectionId(electionId);
    }

    public List<Party> getPartiesByElectionOrderByVotes(Long electionId) {
        return partyRepository.findByElectionIdOrderByVoteCountDesc(electionId);
    }
}