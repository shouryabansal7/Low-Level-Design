package com.LowLevelDesign.questions.snakeLadder;

import java.util.Map;
import java.util.Queue;

public class GameBoard {

    private Dice dice;
    private Queue<Player> players;
    private Snakes snakes;
    private Ladder ladders;
    private Map<String,Integer> playerCurrentPosition;
    int boardSize;

    public GameBoard(Dice dice, Queue<Player> players, Snakes snakes, Ladder ladders, Map<String, Integer> playerCurrentPosition, int boardSize) {
        this.dice = dice;
        this.players = players;
        this.snakes = snakes;
        this.ladders = ladders;
        this.playerCurrentPosition = playerCurrentPosition;
        this.boardSize = boardSize;
    }

    void startGame(){
        while(!players.isEmpty()){
            Player current = players.poll();
            int currentPos = playerCurrentPosition.get(current.getPlayerName());
            int diceVal = dice.rollDice();
            int nextCell = diceVal+currentPos;
            if(nextCell>boardSize){
                //put the player back in queue
                players.offer(current);
            }else if(nextCell==boardSize){
                System.out.println(current.getPlayerName() + " won the game");
            }else {
                //check for snakes
                if (snakes.getSnakes().containsKey(nextCell)) {
                    System.out.println(current.getPlayerName() + " bitten by snake");
                    nextCell = snakes.getSnakes().get(nextCell);
                }else if(ladders.getLadder().containsKey(nextCell)){
                    System.out.println(current.getPlayerName() + " gets a ladder");
                    nextCell = ladders.getLadder().get(nextCell);
                    if(nextCell==boardSize){
                        System.out.println(current.getPlayerName() + " won the game");
                        continue;
                    }
                }
                playerCurrentPosition.put(current.getPlayerName(),nextCell);
                System.out.println(current.getPlayerName() + " is at the position "+nextCell);
                players.offer(current);
            }

        }
    }
}
