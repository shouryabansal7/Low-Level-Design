package com.LowLevelDesign.questions.tictactoe.rules;

import com.LowLevelDesign.questions.tictactoe.Board;
import com.LowLevelDesign.questions.tictactoe.player.Symbol;

public interface TicTacToeRules {
    boolean isValidMove(Board board, int row, int col);
    boolean checkWinCondition(Board board, Symbol symbol);
    boolean checkDrawCondition(Board board);
}
