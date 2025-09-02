package com.example.moviedatabase;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.LightBase;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.List;

public class ProductionCompanyPage {
    @FXML
    Label companyName;

    List<Movies>recentMoviesList;
    Stage stage;
    Scene scene;
    Parent root;
    String productionCompanyName;

    @FXML
    void initialize(){
        companyName.setText(Homepage.username.toUpperCase());
    }
    public void setProductionCompanyName(String productionCompanyName) {
        this.productionCompanyName = productionCompanyName;
        companyName.setText(Homepage.username.toUpperCase());
    }

    public void recentMovies(ActionEvent event) throws IOException, ClassNotFoundException {

        FXMLLoader loader= new FXMLLoader(getClass().getResource("recentmovietable.fxml"));
        root=loader.load();

        HelloApplication.recentMovieTableController=loader.getController();


        stage=(Stage)((Node)event.getSource()).getScene().getWindow();
        scene=new Scene(root);
        stage.setScene(scene);
        stage.show();

    }

    public void logOut(ActionEvent event)throws Exception{

        Alert alert=new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Logout");
        alert.setHeaderText("You are about to logout");
        alert.setContentText("Are you sure you want to logout?");
        if(alert.showAndWait().get()== ButtonType.OK) {
            System.out.println("Successfully logged out");
            FXMLLoader loader=new FXMLLoader(getClass().getResource("homepage.fxml"));
            root=loader.load();
            stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
            scene=new Scene(root);
            stage.setScene(scene);
            stage.show();
        }
    }

    public void maxRevenueMovies(ActionEvent event) throws IOException {

        FXMLLoader loader=new FXMLLoader(getClass().getResource("maxrevenuemovies.fxml"));
        root=loader.load();
        HelloApplication.maxRevenueMoviesController=loader.getController();
        stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
        scene=new Scene(root);
        stage.setScene(scene);
        stage.show();

    }
    public void transferMovie(ActionEvent event)throws Exception{
        FXMLLoader loader=new FXMLLoader(getClass().getResource("transfermovie.fxml"));
        root=loader.load();
        stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
        scene=new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void totalProfit(ActionEvent event) throws Exception{
        FXMLLoader loader=new FXMLLoader(getClass().getResource("totalProfit.fxml"));
        root=loader.load();
        TotalProfit totalProfit=loader.getController();
        totalProfit.total_profit(Homepage.username);
        stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
        scene=new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    public void addMovie(ActionEvent event) throws IOException {
        FXMLLoader loader=new FXMLLoader(getClass().getResource("addMovie.fxml"));
        root=loader.load();
        stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
        scene=new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    public void showAllMovies(ActionEvent event)throws Exception{
        FXMLLoader loader=new FXMLLoader(getClass().getResource("showallmovies.fxml"));
        root=loader.load();
        HelloApplication.showAllMoviesController=loader.getController();
        stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
        scene=new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
