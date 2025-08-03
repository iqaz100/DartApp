package sample;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class Controller {

    @FXML
    public Button newGameButton;

    @FXML
    public void closeAppOnClick(ActionEvent actionEvent) {
        System.exit(0);
    }

    @FXML
    public void showScoreboardOnClick(ActionEvent actionEvent) {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("scoreboardWindow.fxml"));
        Parent window4 = null;
        try {
            window4 = (Parent) fxmlLoader.load();
        } catch (IOException e) {
            e.printStackTrace();
        }
        ScoreboardWindowController scoreboardWindowController = fxmlLoader.getController();
        Stage stage = new Stage();
        stage.setTitle("Dart Application");
        stage.setScene(new Scene(window4));
        stage.show();
    }

    @FXML
    public void startNewGameOnClick(ActionEvent actionEvent) {
        Stage stage2 = (Stage) newGameButton.getScene().getWindow();
        stage2.close();
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("settingsWindow.fxml"));
        Parent window1 = null;
        try {
            window1 = (Parent) fxmlLoader.load();
        } catch (IOException e) {
            e.printStackTrace();
        }
        Stage stage = new Stage();
        stage.setTitle("Dart Application");
        stage.setScene(new Scene(window1));
        stage.show();
    }
}
