package com.example.moviedatabase;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class AddNewMovie {
    Stage stage;
    Scene scene;
    Parent root;
    @FXML
    Label confirmation;
    @FXML
    TextField title;
    @FXML
    Label titleWarning;
    @FXML
    TextField genre1;
    @FXML
     Label genreWarning;
    @FXML
    TextField genre2;
    @FXML
    TextField genre3;
    @FXML
    TextField budget;

    @FXML
    Label budgeWarning;
    @FXML
    TextField revenue;
    @FXML
    TextField runningTime;
    @FXML
    Label timeWarning;
    @FXML
    TextField releaseYear;
    @FXML
    Label yearWarning;
    @FXML
     Label revenueWarning;
    static List<String> movieNames;

    public void goBack(ActionEvent event) throws IOException {
        FXMLLoader loader= new FXMLLoader(getClass().getResource("productionCompanyPage.fxml"));
        root=loader.load();
        stage=(Stage)((Node)event.getSource()).getScene().getWindow();
        scene=new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    public void addMovie(ActionEvent event) throws IOException {
        movieNames=new ArrayList<>();
        for(Movies m:Homepage.recentMovies){
            movieNames.add(m.getTitle().toLowerCase());
        }

        if(title.getText().equals("")) titleWarning.setText("*required");
        else if(genre1.getText().equals("")) genreWarning.setText("*required");
        else if(budget.getText().equals("")) budgeWarning.setText("*required");
        else if(revenue.getText().equals("")) revenueWarning.setText("*required");
        else if(releaseYear.getText().equals("")) yearWarning.setText("*required");
        else if(runningTime.getText().equals("")) timeWarning.setText("*required");
        else if(movieNames.contains(title.getText().toLowerCase())){
            confirmation.setText("Movie already exists");
        }
        else {
            try {
                String sTitle, sGenre1, sGenre2, sGenre3;
                int sBudget, sRevenue, sYearOfRelease, sRunningTime;
                sTitle = title.getText();
                sGenre1 = genre1.getText();
                sGenre2 = genre2.getText();
                sGenre3 = genre3.getText();
                sBudget = Integer.parseInt(budget.getText());
                sRevenue = Integer.parseInt(revenue.getText());
                sYearOfRelease = Integer.parseInt(releaseYear.getText());
                sRunningTime = Integer.parseInt(runningTime.getText());

                Movies movie = new Movies(sTitle, sYearOfRelease, sGenre1, sGenre2, sGenre3, sRunningTime, Homepage.username, sBudget, sRevenue);

                Socket socket = new Socket("127.0.0.1", HelloApplication.port);
                ObjectOutputStream outputStream = new ObjectOutputStream(socket.getOutputStream());
                outputStream.writeObject("ADD");
                outputStream.writeObject(movie);
                confirmation.setText("Movie added Successfully");
                socket.close();
            }
            catch (Exception e){
                confirmation.setText("Invalid Input");
            }

        }

    }
}
