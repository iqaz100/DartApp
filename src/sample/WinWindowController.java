package sample;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class WinWindowController {

    @FXML
    public Label winLabel;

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

    public void backToMenuOnClick(ActionEvent actionEvent) {
    }
}
