package ca.hccis.nhl.bo;

import ca.hccis.nhl.jpa.entity.PlayerTrackerData;

import java.util.ArrayList;

public class PlayerTrackerValidationBO {

    public static ArrayList<String> validateInput(PlayerTrackerData playerTrackerData) {
        ArrayList<String> errors = new ArrayList<>();

        if (playerTrackerData.getPlayerShots() < playerTrackerData.getPlayerGoals()) {
            errors.add("Player Shots must be greater than or equal to Player Goals");
        }
        if (playerTrackerData.getPlayerWins()+playerTrackerData.getPlayerLosses()<playerTrackerData.getPlayerMatches()) {
            errors.add("Wins + losses cannot be greater than Matches played");
        }
        return errors;
    }

}
