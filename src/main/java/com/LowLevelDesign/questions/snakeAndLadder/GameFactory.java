package com.LowLevelDesign.questions.snakeAndLadder;

import com.LowLevelDesign.questions.snakeAndLadder.boardSetupStrategy.BoardSetupStrategy;
import com.LowLevelDesign.questions.snakeAndLadder.boardSetupStrategy.RandomBoardSetupStrategy;
import com.LowLevelDesign.questions.snakeAndLadder.boardSetupStrategy.StandardBoardSetupStrategy;
import com.LowLevelDesign.questions.snakeAndLadder.models.Dice;

public class GameFactory {
    public static SnakeLadderGame createStandardGame() {
        Board board = new Board(10);  // Standard 10x10 board
        BoardSetupStrategy strategy = new StandardBoardSetupStrategy();
        board.setupBoard(strategy);

        Dice dice = new Dice(6);  // Standard 6-faced dice

        return new SnakeLadderGame(board, dice);
    }

    public static SnakeLadderGame createRandomGame(int boardSize, RandomBoardSetupStrategy.Difficulty difficulty) {
        Board board = new Board(boardSize);
        BoardSetupStrategy strategy = new RandomBoardSetupStrategy(difficulty);
        board.setupBoard(strategy);

        Dice dice = new Dice(6);

        return new SnakeLadderGame(board, dice);
    }

    public static SnakeLadderGame createCustomGame(int boardSize, BoardSetupStrategy strategy) {
        Board board = new Board(boardSize);
        board.setupBoard(strategy);

        Dice dice = new Dice(6);

        return new SnakeLadderGame(board, dice);
    }
}
