package com.example.evoting.model;

import jakarta.persistence.*;

@Entity
@Table(name = "parties")
public class Party {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String symbol;
    private String leader;
    private String manifesto;

    @ManyToOne
    @JoinColumn(name = "election_id", nullable = false)
    private Election election;

    private int voteCount = 0;

    // Constructors
    public Party() {}

    public Party(String name, String symbol, String leader, String manifesto, Election election) {
        this.name = name;
        this.symbol = symbol;
        this.leader = leader;
        this.manifesto = manifesto;
        this.election = election;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSymbol() { return symbol; }
    public void setSymbol(String symbol) { this.symbol = symbol; }
    public String getLeader() { return leader; }
    public void setLeader(String leader) { this.leader = leader; }
    public String getManifesto() { return manifesto; }
    public void setManifesto(String manifesto) { this.manifesto = manifesto; }
    public Election getElection() { return election; }
    public void setElection(Election election) { this.election = election; }
    public int getVoteCount() { return voteCount; }
    public void setVoteCount(int voteCount) { this.voteCount = voteCount; }
}