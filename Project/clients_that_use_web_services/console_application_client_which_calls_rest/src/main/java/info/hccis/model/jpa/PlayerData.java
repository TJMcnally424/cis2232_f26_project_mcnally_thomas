package info.hccis.model.jpa;


import info.hccis.student.util.CisUtility;

public class PlayerData {

    public PlayerData() {


    }

    private Integer id;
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
    private Integer playerPoints;
    private Double playerPointsPerGame;
    private Double playerScoringPercentage;

    public void getInformation(){
        this.playerFirstName = CisUtility.getInputString("First Name");
        this.playerLastName = CisUtility.getInputString("Last Name");
        this.playerPosition = CisUtility.getInputString("Position");
        this.playerGoals = CisUtility.getInputInt("Goals");
        this.playerAssists = CisUtility.getInputInt("Assists");
        this.playerShots = CisUtility.getInputInt("Shots");
        this.playerSaves = CisUtility.getInputInt("Saves");
        this.playerMatches = CisUtility.getInputInt("Matches");
        this.playerWins = CisUtility.getInputInt("Wins");
        this.playerLosses = CisUtility.getInputInt("Losses");
        this.playerPenaltyMin = CisUtility.getInputFloat("Penalty Mins");
    }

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


    public void display() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "\n=============== NHL PLAYER ===============\n" +
                "  Player ID:                 " + this.id + "\n" +
                "  Player First Name:         " + playerFirstName + "\n" +
                "  Player Last Name:          " + playerLastName + "\n" +
                "  Player Position:           " + playerPosition + "\n" +
                "  Player Goals:              " + playerGoals + "\n" +
                "  Player Assists:            " + playerAssists + "\n" +
                "  Player Penalty Min:        " + playerPenaltyMin + "\n" +
                "  Player Matches:            " + playerMatches + "\n" +
                "  Player Wins :              " + playerWins + "\n" +
                "  Player Losses:             " + playerLosses + "\n" +
                "  Player Shots:              " + playerShots + "\n" +
                "  Player Saves:              " + playerSaves + "\n" +
                "  Player Points:             " + playerPoints + "\n" +
                "  Player Points per Game:    " + playerPointsPerGame + "\n" +
                "  Player Scoring Percentage: " + playerScoringPercentage + "\n" +
                "---------------------------------\n";
    }

}