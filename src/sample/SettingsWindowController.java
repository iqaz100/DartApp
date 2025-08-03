package sample;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class SettingsWindowController {

    @FXML
    private TextField firstPlayerName;

    @FXML
    private TextField secondPlayerName;


    public void startGameOnClick(ActionEvent actionEvent) {
        Stage stage2 = (Stage) firstPlayerName.getScene().getWindow();
        stage2.close();
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("gameWindow.fxml"));
        Parent window2 = null;
        try {
            window2 = (Parent) fxmlLoader.load();
        } catch (IOException e) {
            e.printStackTrace();
        }
        GameWindowController gameWindowController = fxmlLoader.getController();
        gameWindowController.setPlayer1NameLabel(firstPlayerName.getText());
        gameWindowController.setPlayer2NameLabel(secondPlayerName.getText());
        gameWindowController.currentPlayerLabel.setText(firstPlayerName.getText());
        Stage stage = new Stage();
        stage.setTitle("Dart Application");
        stage.setScene(new Scene(window2));
        stage.show();
    }


}
