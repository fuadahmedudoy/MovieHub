package com.example.moviedatabase;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Stack;

public class RecentMovieTable {

    @FXML
    Label header;
    @FXML
    TableView<Movies> Table;
    @FXML
    TableColumn<Movies,String> titleColumn;
    @FXML
    TableColumn<Movies,Integer>yearColumn;
    @FXML
    TableColumn<Movies,String>genre1Column;
    @FXML
    TableColumn<Movies,String>genre2Column;
    @FXML
    TableColumn<Movies,String>genre3Column;
    @FXML
    TableColumn<Movies,Integer>budgetColumn;
    @FXML
    TableColumn<Movies,Integer>timeColumn;
    @FXML
    TableColumn<Movies,Integer>revenueColumn;

    static List<Movies> recentMoviesList;
    String productionCompanyName;
    Stage stage;
    Scene scene;
    Parent root;

    @FXML
    void initialize(){
        titleColumn.setCellValueFactory((new PropertyValueFactory<Movies,String>("title")));
        yearColumn.setCellValueFactory((new PropertyValueFactory<Movies,Integer>("year_of_release")));
        genre1Column.setCellValueFactory((new PropertyValueFactory<Movies,String>("genre1")));
        genre2Column.setCellValueFactory((new PropertyValueFactory<Movies,String>("genre2")));
        genre3Column.setCellValueFactory((new PropertyValueFactory<Movies,String>("genre3")));
        budgetColumn.setCellValueFactory((new PropertyValueFactory<Movies,Integer>("budget")));
        timeColumn.setCellValueFactory((new PropertyValueFactory<Movies,Integer>("running_time")));
        revenueColumn.setCellValueFactory((new PropertyValueFactory<Movies,Integer>("revenue")));
        Table.setItems(FXCollections.observableList(recentMoviesList));

        header.setText(Homepage.username);

        Table.setOnMouseClicked((MouseEvent event)->{
            if(event.getClickCount()==2){
                String name=Table.getSelectionModel().getSelectedItem().getTitle();
                ShowTrailer.movieName=name;

                FXMLLoader loader=new FXMLLoader(getClass().getResource("showTrailer.fxml"));
                try {
                    root = loader.load();
                }catch (Exception e){
                    e.printStackTrace();
                }
                stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
                scene=new Scene(root);
                stage.setScene(scene);
                stage.show();
            }
        });

    }
    public void goBack(ActionEvent event) throws IOException {
        FXMLLoader loader=new FXMLLoader(getClass().getResource("productionCompanyPage.fxml"));
        root=loader.load();
        stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
        scene=new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public static void recent_movie(){
        int year = 0;
        List<Movies> list=new ArrayList<>();
        for (Movies m : Homepage.recentMovies) {
            if (Homepage.username.equalsIgnoreCase(m.getProduction_company())) {
                if (m.getYear_of_release() > year) year = m.getYear_of_release();
            }
        }
        for (Movies m : Homepage.recentMovies) {
            if (Homepage.username.equalsIgnoreCase(m.getProduction_company()) && m.getYear_of_release() == year) {
                list.add(m);
            }
        }
        recentMoviesList=list;
    }
}
