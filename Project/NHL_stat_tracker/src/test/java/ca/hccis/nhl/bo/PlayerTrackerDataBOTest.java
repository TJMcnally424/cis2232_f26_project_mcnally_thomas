package ca.hccis.nhl.bo;

import ca.hccis.nhl.bo.PlayerTrackerBO;
import ca.hccis.nhl.jpa.entity.PlayerTrackerData;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PlayerTrackerDataBOTest {

    @Test
    void calculateScoringPercentage_5g10s() {
        PlayerTrackerData playerTrackerData= new PlayerTrackerData();
        playerTrackerData.setPlayerGoals(5);
        playerTrackerData.setPlayerShots(10);

        double actual = PlayerTrackerBO.scoringPercentage(playerTrackerData);

        Assertions.assertEquals(50, actual);
    }

    @Test
    void calculatePoints_5g5a() {
        PlayerTrackerData playerTrackerData= new PlayerTrackerData();
        playerTrackerData.setPlayerGoals(5);
        playerTrackerData.setPlayerAssists(5);

        int actual = PlayerTrackerBO.totalPoints(playerTrackerData);

        Assertions.assertEquals(10, actual);
    }

    @Test
    void calculatePointsPerGame_5g5a10m() {
        PlayerTrackerData playerTrackerData= new PlayerTrackerData();
        playerTrackerData.setPlayerGoals(5);
        playerTrackerData.setPlayerAssists(5);
        playerTrackerData.setPlayerMatches(10);

        double actual = PlayerTrackerBO.pointsPerGame(playerTrackerData);

        Assertions.assertEquals(1, actual);
    }


}