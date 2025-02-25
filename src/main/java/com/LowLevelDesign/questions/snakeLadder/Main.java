package com.LowLevelDesign.questions.snakeLadder;

import com.LowLevelDesign.questions.tictactoe.TicTacToeGame;

import java.util.*;

public class Main {
    public static void main(String args[]){
        Dice dice = new Dice(2);
        Player player1 = new Player("mike",1);
        Player player2 = new Player("harvey",2);
        Map<String,Integer> currentPos = new HashMap<>();
        currentPos.put(player1.getPlayerName(), 0);
        currentPos.put(player2.getPlayerName(),0);
        Map<Integer,Integer> snakes = new HashMap<>();
        Map<Integer,Integer> ladders = new HashMap<>();
        Snakes snakes1 = new Snakes(snakes);
        Ladder ladder = new Ladder(ladders);
        Queue<Player> players = new LinkedList<>();
        players.add(player1);
        players.add(player2);
        snakes.put(20,10);
        ladders.put(30,50);
        GameBoard gameBoard = new GameBoard(dice,players,snakes1,ladder,currentPos,50);
        System.out.println("Game started");
        gameBoard.startGame();
        System.out.println("Game ended");
    }
}
