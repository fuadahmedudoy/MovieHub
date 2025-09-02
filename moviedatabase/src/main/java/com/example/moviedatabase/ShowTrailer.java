package com.example.moviedatabase;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class ShowTrailer implements Initializable {
    private WebEngine webEngine;
    @FXML
    private WebView webView;
    private Stage stage;
    private Scene scene;
    private Parent root;
    static String movieName;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        webEngine=webView.getEngine();
        System.out.println(movieName);
        System.out.println(HelloApplication.movieTrailers.get(movieName.toLowerCase()));
        webEngine.load(HelloApplication.movieTrailers.get(movieName.toLowerCase()));
    }

    public void goToHome(ActionEvent event)throws Exception{
        webEngine.load(null);
        FXMLLoader loader=new FXMLLoader(getClass().getResource("productionCompanyPage.fxml"));
        root=loader.load();
        stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
        scene=new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

}
