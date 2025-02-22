package com.LowLevelDesign.questions.tictactoe;

import com.LowLevelDesign.questions.tictactoe.playingPiece.PlayingPiece;
import com.LowLevelDesign.questions.tictactoe.playingPiece.PlayingPiece_O;
import com.LowLevelDesign.questions.tictactoe.playingPiece.PlayingPiece_X;

import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class TicTacToeGame {

    Deque<Player> players;

    Board gameBoard;

    TicTacToeGame(){
        players = new LinkedList<>();
        PlayingPiece_X playingPiece_x = new PlayingPiece_X();
        PlayingPiece_O playingPiece_o = new PlayingPiece_O();
        Player player1 = new Player(playingPiece_x,"mike");
        Player player2 = new Player(playingPiece_o,"harvey");

        players.add(player1);
        players.add(player2);

        gameBoard = new Board(3);
    }

    public String startGame(){
        boolean noWinner = true;
        while(noWinner){
            Player playerTurn = players.removeFirst();
            List<List<Integer>> freeCells = gameBoard.getFreeCells();
            if(freeCells.isEmpty()){
                noWinner = false;
                continue;
            }

            System.out.print("Player: " + playerTurn.name + " Enter row,column: ");
            Scanner scanner = new Scanner(System.in);
            String s = scanner.nextLine();
            String[] vals = s.split(",");
            int inputR = Integer.valueOf(vals[0]);
            int inputC = Integer.valueOf(vals[1]);

            boolean pieceAddedSuccessfully = gameBoard.addPiece(inputR,inputC,playerTurn.playingPiece);

            if(!pieceAddedSuccessfully){
                System.out.println("Incorrect Position Chosen, try again");
                players.add(playerTurn);
                continue;
            }
            players.addLast(playerTurn);

            boolean winner = isThereWinner(inputR,inputC,playerTurn.playingPiece.pieceType);
            if(winner){
                return playerTurn.name;
            }
        }
        return "Tie";
    }

    public boolean isThereWinner(int row, int col, PieceType pieceType){
        boolean rowMatch = true;
        boolean colMatch = true;
        boolean diaMatch = true;
        boolean antiDiaMatch = true;

        for(int i=0;i<gameBoard.size;i++){
            if(gameBoard.board[row][i]==null || gameBoard.board[row][i].pieceType != pieceType){
                rowMatch=false;
            }
        }

        for(int i=0;i<gameBoard.size;i++){
            if(gameBoard.board[i][col]==null || gameBoard.board[i][col].pieceType != pieceType){
                colMatch=false;
            }
        }

        for(int i=0,j=0;i<gameBoard.size;i++,j++){
            if(gameBoard.board[i][j]==null || gameBoard.board[i][j].pieceType != pieceType){
                diaMatch=false;
            }
        }

        for(int i=0,j= gameBoard.size-1;i<gameBoard.size;i++,j--){
            if(gameBoard.board[i][j]==null || gameBoard.board[i][j].pieceType != pieceType){
                antiDiaMatch=false;
            }
        }

        return rowMatch | colMatch | antiDiaMatch | diaMatch;
    }
}
