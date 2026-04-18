package com.LowLevelDesign.questions.snakeAndLadder.rules;

import com.LowLevelDesign.questions.snakeAndLadder.Board;

public interface Rules {
    boolean isValidMove(int currentPos, int diceValue, int boardSize);
    int calculateNewPosition(int currentPos, int diceValue, Board board);
    boolean checkWinCondition(int position, int boardSize);
}
