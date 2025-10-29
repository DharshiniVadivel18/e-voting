package com.example.evoting.repository;

import com.example.evoting.model.Election;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ElectionRepository extends JpaRepository<Election, Long> {
    List<Election> findByStatus(Election.ElectionStatus status);

    @Query("SELECT e FROM Election e WHERE e.startTime <= :now AND e.endTime >= :now")
    List<Election> findActiveElections(LocalDateTime now);

    List<Election> findByEndTimeBefore(LocalDateTime endTime);
}