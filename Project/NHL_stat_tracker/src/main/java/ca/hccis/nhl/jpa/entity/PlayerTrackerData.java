package ca.hccis.nhl.jpa.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.ColumnDefault;

@Entity
@Table(name = "playertrackerdata", schema = "cis2232_nhl_tracker")
public class PlayerTrackerData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 50)
    @NotNull
    @Column(name = "playerFirstName", nullable = false, length = 50)
    @NotEmpty
    private String playerFirstName;

    @Size(max = 50)
    @NotNull
    @Column(name = "playerLastName", nullable = false, length = 50)
    @NotEmpty
    private String playerLastName;

    @Size(max = 50)
    @NotNull
    @NotEmpty
    @Column(name = "playerPosition", nullable = false, length = 50)
    private String playerPosition;

    @Column(name = "playerGoals")
    @NotNull
    private Integer playerGoals;

    @Column(name = "playerAssists")
    @NotNull
    private Integer playerAssists;

    @Column(name = "playerPenaltyMin")
    @NotNull
    private Float playerPenaltyMin;

    @Column(name = "playerMatches")
    @NotNull
    private Integer playerMatches;

    @Column(name = "playerWins")
    @NotNull
    private Integer playerWins;

    @Column(name = "playerLosses")
    @NotNull
    private Integer playerLosses;

    @Column(name = "playerShots")
    @NotNull
    private Integer playerShots;

    @Column(name = "playerSaves")
    @NotNull
    private Integer playerSaves;

    @Column(name = "playerPoints")
    private Integer playerPoints;

    @ColumnDefault("5")
    @Column(name = "playerPointsPerGame")
    private Double playerPointsPerGame;

    @ColumnDefault("5")
    @Column(name = "playerScoringPercentage")
    private Double playerScoringPercentage;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPlayerFirstName() {
        return playerFirstName;
    }

    public void setPlayerFirstName(String playerFirstName) {
        this.playerFirstName = playerFirstName;
    }

    public String getPlayerLastName() {
        return playerLastName;
    }

    public void setPlayerLastName(String playerLastName) {
        this.playerLastName = playerLastName;
    }

    public String getPlayerPosition() {
        return playerPosition;
    }

    public void setPlayerPosition(String playerPosition) {
        this.playerPosition = playerPosition;
    }

    public Integer getPlayerGoals() {
        return playerGoals;
    }

    public void setPlayerGoals(Integer playerGoals) {
        this.playerGoals = playerGoals;
    }

    public Integer getPlayerAssists() {
        return playerAssists;
    }

    public void setPlayerAssists(Integer playerAssists) {
        this.playerAssists = playerAssists;
    }

    public Float getPlayerPenaltyMin() {
        return playerPenaltyMin;
    }

    public void setPlayerPenaltyMin(Float playerPenaltyMin) {
        this.playerPenaltyMin = playerPenaltyMin;
    }

    public Integer getPlayerMatches() {
        return playerMatches;
    }

    public void setPlayerMatches(Integer playerMatches) {
        this.playerMatches = playerMatches;
    }

    public Integer getPlayerWins() {
        return playerWins;
    }

    public void setPlayerWins(Integer playerWins) {
        this.playerWins = playerWins;
    }

    public Integer getPlayerLosses() {
        return playerLosses;
    }

    public void setPlayerLosses(Integer playerLosses) {
        this.playerLosses = playerLosses;
    }

    public Integer getPlayerShots() {
        return playerShots;
    }

    public void setPlayerShots(Integer playerShots) {
        this.playerShots = playerShots;
    }

    public Integer getPlayerSaves() {
        return playerSaves;
    }

    public void setPlayerSaves(Integer playerSaves) {
        this.playerSaves = playerSaves;
    }

    public Integer getPlayerPoints() {
        return playerPoints;
    }

    public void setPlayerPoints(Integer playerPoints) {
        this.playerPoints = playerPoints;
    }

    public Double getPlayerPointsPerGame() {
        return playerPointsPerGame;
    }

    public void setPlayerPointsPerGame(Double playerPointsPerGame) {
        this.playerPointsPerGame = playerPointsPerGame;
    }

    public Double getPlayerScoringPercentage() {
        return playerScoringPercentage;
    }

    public void setPlayerScoringPercentage(Double playerScoringPercentage) {
        this.playerScoringPercentage = playerScoringPercentage;
    }

}