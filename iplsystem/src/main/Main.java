package main;
import model.Player;
import controller.PlayerController;
import view.PlayerView;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        PlayerController controller = new PlayerController();
        PlayerView view = new PlayerView();

        // Add players for DRH team
        controller.addPlayer(new Player(1, "Virat Kohli", "DRH", "Batsman"));
        controller.addPlayer(new Player(2, "Rashid Khan", "DRH", "Bowler"));
        controller.addPlayer(new Player(3, "Hardik Pandya", "DRH", "All-rounder"));

        // Update player stats
        controller.updateRuns(1, 1200);
        controller.updateWickets(2, 45);
        controller.updateRuns(3, 600);
        controller.updateWickets(3, 30);

        // Display details for player with ID 1
        Player player = controller.getPlayerById(1);
        view.displayPlayerDetails(player);

        // Display team roster for DRH
        List<Player> drhPlayers = controller.getPlayersByTeam("DRH");
        view.displayTeamRoster("DRH", drhPlayers);

        // Display top scorer and wicket-taker overall
        view.displayTopScorer(controller.getTopScorer());
        view.displayTopWicketTaker(controller.getTopWicketTaker());
    }
}
