package com.example.evoting.repository;

import com.example.evoting.model.Vote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface VoteRepository extends JpaRepository<Vote, Long> {
    boolean existsByVoterIdAndElectionId(Long voterId, Long electionId);

    Optional<Vote> findByVoterIdAndElectionId(Long voterId, Long electionId);

    @Query("SELECT COUNT(v) FROM Vote v WHERE v.election.id = :electionId")
    int countByElectionId(Long electionId);

    @Query("SELECT COUNT(v) FROM Vote v WHERE v.party.id = :partyId")
    int countByPartyId(Long partyId);
}