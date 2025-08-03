package sample;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class ScoreboardWindowController implements Initializable {
    public TableView<Score> scoreboardTable;
    public TableColumn<Score,String> nicknameColumn;
    public TableColumn<Score,Integer> moveCountColumn;
    public TableColumn<Score,String> dateColumn;

    public List<Score> scoreList = new ArrayList<>();

    ObservableList<Score> list = FXCollections.observableArrayList();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            readFromFile();
        } catch (IOException e) {
            e.printStackTrace();
        }

        nicknameColumn.setCellValueFactory(new PropertyValueFactory<Score,String>("nickname"));
        moveCountColumn.setCellValueFactory(new PropertyValueFactory<Score,Integer>("numberOfMoves"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<Score,String>("dateOfGame"));

        scoreboardTable.setItems(list);

        scoreboardTable.getSortOrder().add(moveCountColumn);
        scoreboardTable.sort();
    }

    private void readFromFile() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("wyniki.txt"));

        String currLine;

        while((currLine = br.readLine()) != null){
            String[] attributes = currLine.split(",");
            Score score = new Score(attributes[0],Integer.parseInt(attributes[1]),attributes[2]);
            scoreList.add(score);
            list.add(score);
        }
    }
}
