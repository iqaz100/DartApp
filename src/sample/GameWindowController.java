package sample;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.Tooltip;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class GameWindowController {

    private ArrayList<Tooltip> tooltips = new ArrayList<>();

    @FXML
    public TextField throw1TextField;

    @FXML
    public TextField throw2TextField;

    @FXML
    public TextField throw3TextField;

    @FXML
    public ListView<String> player1ListView ;

    @FXML
    public ListView<String> player2ListView;

    @FXML
    public Label currentPlayerLabel;

    public ArrayList<ListView> arrayList2 = new ArrayList<>();

    public ArrayList<Label> playerNames = new ArrayList<>();

    public ArrayList<TextField> playerThrows = new ArrayList<>();

    @FXML
    public Label roundLabel;

    private boolean isAdded  = false;

    private int numberRounds = 1;


    @FXML
    private Label player1NameLabel;

    @FXML
    private Label player2NameLabel;

    @FXML
    private Label player1PointsLeft;

    @FXML
    private Label player2PointsLeft;

    private int[] playersPoints = {501,501};

    private int i = 0;

    //ObservableList<String> list1 = FXCollections.observableArrayList();


    @FXML
    void initialize(){
        //player1ListView.setItems(list1);
        //String tempName = settingsWindowController.getFirstPlayerName();
        //System.out.println(tempName);
        //player1NameLabel.setText(tempName);
    }

    public void setPlayer1NameLabel(String player1Name) {
        this.player1NameLabel.setText(player1Name);
    }

    public void setPlayer2NameLabel(String player1Name) {
        this.player2NameLabel.setText(player1Name);
    }

    private void writeToFile(String filePath, String playerName, int movesCount){
        LocalDate now = LocalDate.now();
        //File file = new File(filePath);
        try {
            // create FileWriter object with file as parameter
            BufferedWriter writer = new BufferedWriter((new FileWriter(filePath, true)));
            writer.append(playerName + "," + movesCount + "," + now +"\n");
            writer.close();


            // create CSVWriter object filewriter object as parameter
//            CSVWriter writer = new CSVWriter(outputfile);
//
//            // adding header to csv
//            String[] header = { "Name", "Class", "Marks" };
//            writer.writeNext(header);
//
//            // add data to csv
//            String[] data1 = { "Aman", "10", "620" };
//            writer.writeNext(data1);
//            String[] data2 = { "Suraj", "10", "630" };
//            writer.writeNext(data2);
//
//            // closing writer connection
//            writer.close();
        }
        catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    private void endGame(){
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("winWindow.fxml"));
        Parent window3 = null;
        try {
            window3 = (Parent) fxmlLoader.load();
        } catch (IOException e) {
            e.printStackTrace();
        }
        WinWindowController winWindowController = fxmlLoader.getController();
        winWindowController.winLabel.setText("Wygrał gracz o imieniu " + currentPlayerLabel.getText() + " Zajęło mu to " + numberRounds + " rund.");
        writeToFile("wyniki.txt",currentPlayerLabel.getText(),numberRounds);
        //GameWindowController gameWindowController = fxmlLoader.getController();
        //gameWindowController.setPlayer1NameLabel(firstPlayerName.getText());
        //gameWindowController.setPlayer2NameLabel(secondPlayerName.getText());
        //gameWindowController.currentPlayerLabel.setText(firstPlayerName.getText());
        Stage stage = new Stage();
        stage.setTitle("Dart Application");
        stage.setScene(new Scene(window3));
        stage.show();
        System.out.println("KONIEC GRY");
    }

    public void countPoints(){
        int tempNumber = 0;
        int multiplier = 1;
        int currentValue;
        try {
            roundLabel.setText("Tura " + (String.valueOf(numberRounds)));
            for (int j = 0; j < 3; j++) {
                if (!playerThrows.get(j).getText().isEmpty()) {
                    if (playerThrows.get(j).getText().charAt(0) == 'D' || playerThrows.get(j).getText().charAt(0) == 'd') {
                        multiplier = 2;
                        currentValue = Integer.parseInt(playerThrows.get(j).getText().substring(1));
                    } else if (playerThrows.get(j).getText().charAt(0) == 'T' || playerThrows.get(j).getText().charAt(0) == 't') {
                        multiplier = 3;
                        currentValue = Integer.parseInt(playerThrows.get(j).getText().substring(1));
                    } else {
                        multiplier = 1;
                        currentValue = Integer.parseInt(playerThrows.get(j).getText());
                    }

                    if (playersPoints[i] >= currentValue * multiplier) {
                        playersPoints[i] -= currentValue * multiplier;
                        tempNumber += currentValue * multiplier;
                    }
                }

            }

            arrayList2.get(i).getItems().add(String.valueOf(tempNumber));

            if (playersPoints[i] == 0) {
                endGame();
            }
            i++;
            if (i > 1) {
                i = 0;
                numberRounds++;
            }
            player1PointsLeft.setText(String.valueOf(playersPoints[0]));
            player2PointsLeft.setText(String.valueOf(playersPoints[1]));
            currentPlayerLabel.setText("Rzuca: " + playerNames.get(i).getText());
            throw1TextField.clear();
            throw2TextField.clear();
            throw3TextField.clear();
            throw1TextField.requestFocus();
        }catch (NumberFormatException e){
            System.out.println("ZLAPALEM");
        }
    }

    public void nextPlayerButtonOnClick(ActionEvent actionEvent) {
        if(!isAdded) {
           arrayList2.add(player1ListView);
            arrayList2.add(player2ListView);
            playerNames.add(player1NameLabel);
            playerNames.add(player2NameLabel);
            playerThrows.add(throw1TextField);
            playerThrows.add(throw2TextField);
            playerThrows.add(throw3TextField);
            isAdded = true;
        }

        countPoints();
    }

    public void nextPlayerButtonOnKey(KeyEvent keyEvent) {
        if(keyEvent.getCode() == KeyCode.ENTER){
            if(!isAdded) {
                arrayList2.add(player1ListView);
                arrayList2.add(player2ListView);
                playerNames.add(player1NameLabel);
                playerNames.add(player2NameLabel);
                playerThrows.add(throw1TextField);
                playerThrows.add(throw2TextField);
                playerThrows.add(throw3TextField);
                isAdded = true;
            }
            countPoints();
        }
    }

}

