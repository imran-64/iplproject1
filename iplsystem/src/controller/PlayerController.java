
package controller;

import model.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PlayerController {

    private List<Player> players;

    public PlayerController() {
        players = new ArrayList<>();
    }

    // Add new player
    public void addPlayer(Player player) {
        players.add(player);
    }

    // Update runs for a player by ID
    public void updateRuns(int playerId, int runs) {
        for (Player p : players) {
            if (p.getId() == playerId) {
                p.setRuns(runs);
                break;
            }
        }
    }

    // Update wickets for a player by ID
    public void updateWickets(int playerId, int wickets) {
        for (Player p : players) {
            if (p.getId() == playerId) {
                p.setWickets(wickets);
                break;
            }
        }
    }

    // Get player by ID
    public Player getPlayerById(int playerId) {
        for (Player p : players) {
            if (p.getId() == playerId) {
                return p;
            }
        }
        return null;
    }

    // Get players by team
    public List<Player> getPlayersByTeam(String team) {
        return players.stream()
                .filter(p -> p.getTeam().equalsIgnoreCase(team))
                .collect(Collectors.toList());
    }

    // Get top scorer overall
    public Player getTopScorer() {
        return players.stream()
                .max((p1, p2) -> Integer.compare(p1.getRuns(), p2.getRuns()))
                .orElse(null);
    }

    // Get top wicket-taker overall
    public Player getTopWicketTaker() {
        return players.stream()
                .max((p1, p2) -> Integer.compare(p1.getWickets(), p2.getWickets()))
                .orElse(null);
    }
}
