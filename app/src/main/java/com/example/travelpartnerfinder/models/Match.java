package com.example.travelpartnerfinder.models;

public class Match {
    private String matchId;
    private String user1Id;
    private String user2Id;
    private String status; // pending, accepted, rejected

    public Match() {}

    public Match(String matchId, String user1Id, String user2Id, String status) {
        this.matchId = matchId;
        this.user1Id = user1Id;
        this.user2Id = user2Id;
        this.status = status;
    }

    public String getMatchId() { return matchId; }
    public void setMatchId(String matchId) { this.matchId = matchId; }

    public String getUser1Id() { return user1Id; }
    public void setUser1Id(String user1Id) { this.user1Id = user1Id; }

    public String getUser2Id() { return user2Id; }
    public void setUser2Id(String user2Id) { this.user2Id = user2Id; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
