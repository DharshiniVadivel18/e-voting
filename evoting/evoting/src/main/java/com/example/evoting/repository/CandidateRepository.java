package com.example.evoting.repository;

import com.example.evoting.model.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CandidateRepository extends JpaRepository<Candidate, Long> {
    List<Candidate> findByElectionId(Long electionId);

    @Query("SELECT c FROM Candidate c WHERE c.election.id = :electionId ORDER BY c.voteCount DESC")
    List<Candidate> findByElectionIdOrderByVoteCountDesc(Long electionId);
}