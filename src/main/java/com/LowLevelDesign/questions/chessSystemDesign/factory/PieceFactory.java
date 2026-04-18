package com.LowLevelDesign.questions.chessSystemDesign.factory;

import com.LowLevelDesign.questions.chessSystemDesign.enums.Color;
import com.LowLevelDesign.questions.chessSystemDesign.enums.PieceType;
import com.LowLevelDesign.questions.chessSystemDesign.model.*;

public class PieceFactory {
    public static Piece createPiece(PieceType type, Color color) {
        switch (type) {
            case KING: return new King(color);
            case QUEEN: return new Queen(color);
            case ROOK: return new Rook(color);
            case BISHOP: return new Bishop(color);
            case KNIGHT: return new Knight(color);
            case PAWN: return new Pawn(color);
            default: return null;
        }
    }
}
