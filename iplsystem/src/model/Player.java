// src/model/Player.java
package model;

public class Player {
    private int id;
    private String name;
    private String team;  // e.g. "DRH"
    private String role;  // e.g. "Batsman", "Bowler", "All-rounder"
    private int runs;
    private int wickets;

    public Player(int id, String name, String team, String role) {
        this.id = id;
        this.name = name;
        this.team = team;
        this.role = role;
        this.runs = 0;
        this.wickets = 0;
    }

    // Getters and setters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getTeam() { return team; }
    public String getRole() { return role; }
    public int getRuns() { return runs; }
    public int getWickets() { return wickets; }

    public void setRuns(int runs) { this.runs = runs; }
    public void setWickets(int wickets) { this.wickets = wickets; }

    @Override
    public String toString() {
        return "Player [id=" + id + ", name=" + name + ", team=" + team +
               ", role=" + role + ", runs=" + runs + ", wickets=" + wickets + "]";
    }
}
