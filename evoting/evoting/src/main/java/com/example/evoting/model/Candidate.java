package com.example.evoting.model;

import jakarta.persistence.*;

@Entity
@Table(name = "candidates")
public class Candidate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String party;
    private String description;

    @ManyToOne
    @JoinColumn(name = "election_id", nullable = false)
    private Election election;

    private int voteCount = 0;

    // Constructors
    public Candidate() {}

    public Candidate(String name, String party, String description, Election election) {
        this.name = name;
        this.party = party;
        this.description = description;
        this.election = election;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getParty() { return party; }
    public void setParty(String party) { this.party = party; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Election getElection() { return election; }
    public void setElection(Election election) { this.election = election; }

    public int getVoteCount() { return voteCount; }
    public void setVoteCount(int voteCount) { this.voteCount = voteCount; }
}