package ca.hccis.squash.graphql;

import ca.hccis.squash.jpa.entity.PlayerTrackerData;

public class PlayerTrackerDataInput {
    private String playerFirstName;
    private String playerLastName;
    private String playerPosition;
    private Integer playerGoals;
    private Integer playerAssists;
    private Float playerPenaltyMin;
    private Integer playerMatches;
    private Integer playerWins;
    private Integer playerLosses;
    private Integer playerShots;
    private Integer playerSaves;

    public PlayerTrackerData toEntity() {
        PlayerTrackerData e = new PlayerTrackerData();
        e.setPlayerFirstName(playerFirstName);
        e.setPlayerLastName(playerLastName);
        e.setPlayerPosition(playerPosition);
        e.setPlayerGoals(playerGoals);
        e.setPlayerAssists(playerAssists);
        e.setPlayerPenaltyMin(playerPenaltyMin);
        e.setPlayerMatches(playerMatches);
        e.setPlayerWins(playerWins);
        e.setPlayerLosses(playerLosses);
        e.setPlayerShots(playerShots);
        e.setPlayerSaves(playerSaves);
        // points and scoring percent will be computed in BO before save
        return e;
    }
}