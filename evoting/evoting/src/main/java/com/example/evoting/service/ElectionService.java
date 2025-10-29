package com.example.evoting.service;

import com.example.evoting.model.Election;
import com.example.evoting.repository.ElectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ElectionService {

    @Autowired
    private ElectionRepository electionRepository;

    public List<Election> getAllElections() {
        return electionRepository.findAll();
    }

    public void saveElection(Election election) {
        electionRepository.save(election);
    }

    public Election getElectionById(Long id) {
        return electionRepository.findById(id).orElse(null);
    }

    public void deleteElection(Long id) {
        electionRepository.deleteById(id);
    }

    public List<Election> getActiveElections() {
        return electionRepository.findActiveElections(LocalDateTime.now());
    }

    public List<Election> getElectionsByStatus(Election.ElectionStatus status) {
        return electionRepository.findByStatus(status);
    }

    public void updateElectionStatus() {
        LocalDateTime now = LocalDateTime.now();
        List<Election> elections = getAllElections();

        for (Election election : elections) {
            if (now.isBefore(election.getStartTime())) {
                election.setStatus(Election.ElectionStatus.SCHEDULED);
            } else if (now.isAfter(election.getStartTime()) && now.isBefore(election.getEndTime())) {
                election.setStatus(Election.ElectionStatus.ACTIVE);
            } else if (now.isAfter(election.getEndTime())) {
                election.setStatus(Election.ElectionStatus.COMPLETED);
            }
            saveElection(election);
        }
    }
}