package com.example.evoting.repository;

import com.example.evoting.model.Party;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PartyRepository extends JpaRepository<Party, Long> {
    List<Party> findByElectionId(Long electionId);

    @Query("SELECT p FROM Party p WHERE p.election.id = :electionId ORDER BY p.voteCount DESC")
    List<Party> findByElectionIdOrderByVoteCountDesc(Long electionId);
}