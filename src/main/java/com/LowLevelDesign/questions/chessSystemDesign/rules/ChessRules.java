package com.LowLevelDesign.questions.chessSystemDesign.rules;

import com.LowLevelDesign.questions.chessSystemDesign.enums.Color;
import com.LowLevelDesign.questions.chessSystemDesign.model.Board;
import com.LowLevelDesign.questions.chessSystemDesign.model.Move;

public interface ChessRules {
    boolean isValidMove(Move move, Board board);
    boolean isInCheck(Color color, Board board);
    boolean isCheckmate(Color color, Board board);
    boolean isStalemate(Color color, Board board);
    boolean wouldMoveCauseCheck(Move move, Board board, Color kingColor);
}
