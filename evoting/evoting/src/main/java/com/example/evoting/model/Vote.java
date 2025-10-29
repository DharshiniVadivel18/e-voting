package com.example.evoting.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "votes")
public class Vote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "voter_id", nullable = false)
    private User voter;

    @ManyToOne
    @JoinColumn(name = "election_id", nullable = false)
    private Election election;

    @ManyToOne
    @JoinColumn(name = "party_id", nullable = false)
    private Party party;

    @Column(nullable = false)
    private LocalDateTime votedAt;

    // Constructors
    public Vote() {}

    public Vote(User voter, Election election, Party party) {
        this.voter = voter;
        this.election = election;
        this.party = party;
        this.votedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getVoter() { return voter; }
    public void setVoter(User voter) { this.voter = voter; }
    public Election getElection() { return election; }
    public void setElection(Election election) { this.election = election; }
    public Party getParty() { return party; }
    public void setParty(Party party) { this.party = party; }
    public LocalDateTime getVotedAt() { return votedAt; }
    public void setVotedAt(LocalDateTime votedAt) { this.votedAt = votedAt; }
}