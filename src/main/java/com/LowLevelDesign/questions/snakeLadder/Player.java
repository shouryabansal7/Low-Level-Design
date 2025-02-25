package com.LowLevelDesign.questions.snakeLadder;

public class Player {
    private String playerName;
    private int id;

    public String getPlayerName() {
        return playerName;
    }

    Player(String playerName, int id){
        this.playerName=playerName;
        this.id=id;
    }
}
