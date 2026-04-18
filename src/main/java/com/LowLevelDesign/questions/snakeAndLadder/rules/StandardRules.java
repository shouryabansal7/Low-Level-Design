package com.LowLevelDesign.questions.snakeAndLadder.rules;

import com.LowLevelDesign.questions.snakeAndLadder.Board;
import com.LowLevelDesign.questions.snakeAndLadder.models.BoardEntity;

public class StandardRules implements Rules{
    @Override
    public boolean isValidMove(int currentPos, int diceValue, int boardSize) {
        return (currentPos + diceValue) <= boardSize;
    }

    @Override
    public int calculateNewPosition(int currentPos, int diceValue, Board board) {
        int newPos = currentPos + diceValue;
        BoardEntity entity = board.getEntity(newPos);

        if(entity != null) {
            return entity.getEnd();
        }
        return newPos;
    }

    @Override
    public boolean checkWinCondition(int position, int boardSize) {
        return position == boardSize;
    }
}
