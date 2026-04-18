package com.LowLevelDesign.questions.tictactoe.player;

public class Player {
    int id;
    String name;
    Symbol symbol;
    int score;

    public Player(int playerId, String n, Symbol s) {
        this.id = id;
        name = n;
        symbol = s;
        score = 0;
    }

    public String getName() {
        return name;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public int getScore() {
        return score;
    }

    public void incrementScore() {
        score++;
    }
}
