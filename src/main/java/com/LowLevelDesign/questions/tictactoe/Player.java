package com.LowLevelDesign.questions.tictactoe;

import com.LowLevelDesign.questions.tictactoe.playingPiece.PlayingPiece;

public class Player {

    PlayingPiece playingPiece;
    String name;

    public Player(PlayingPiece playingPiece,String name){
        this.playingPiece = playingPiece;
        this.name = name;
    }
}
