package sample;

import java.util.Date;

public class Score {
    public String nickname;

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public int getNumberOfMoves() {
        return numberOfMoves;
    }

    public void setNumberOfMoves(int numberOfMoves) {
        this.numberOfMoves = numberOfMoves;
    }

    public String getDateOfGame() {
        return dateOfGame;
    }

    public void setDateOfGame(String dateOfGame) {
        this.dateOfGame = dateOfGame;
    }

    public int numberOfMoves;
    public String dateOfGame; //tutaj typ Date powinin byc

    public Score(String nickname,int numberOfMoves,String dateOfGame){
        this.nickname = nickname;
        this.numberOfMoves = numberOfMoves;
        this.dateOfGame = dateOfGame;
    }


}
