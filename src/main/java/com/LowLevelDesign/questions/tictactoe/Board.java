package com.LowLevelDesign.questions.tictactoe;

import ch.qos.logback.core.joran.sanity.Pair;
import com.LowLevelDesign.questions.tictactoe.playingPiece.PlayingPiece;
import org.springframework.boot.json.JsonWriter;

import java.util.ArrayList;
import java.util.List;

public class Board {

    public int size;
    public PlayingPiece[][] board;

    public Board(int size){
        this.size = size;
        this.board = new PlayingPiece[size][size];
    }

    public Boolean addPiece(int row, int col, PlayingPiece playingPiece){
        if(board[row][col]!=null){
            return false;
        }
        board[row][col]=playingPiece;
        return true;
    }

    public List<List<Integer>> getFreeCells(){
        List<List<Integer>> freeCells = new ArrayList<>();
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(board[i][j]==null){
                    List<Integer> rowCol = new ArrayList<>();
                    rowCol.add(i);
                    rowCol.add(j);
                    freeCells.add(rowCol);
                }
            }
        }

        return freeCells;
    }
}
