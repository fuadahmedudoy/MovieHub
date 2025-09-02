package com.example.moviedatabase;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;


public class TotalProfit {

    @FXML
    Label profitStatement1;
    @FXML
    Label profitStatement2;
    @FXML
    Label ProfitStatement3;

    Stage stage;
    Scene scene;
    Parent root;
    static long total_profit;

    public void total_profit(String username) {
        //profitCalculation();
        String Statement2 = "Total profit: " +" $ "+total_profit;
        profitStatement1.setText(Homepage.username.toUpperCase());
        profitStatement2.setText(Statement2);
        ProfitStatement3.setText("Number of Movies: "+Homepage.recentMovies.size());
    }
    public static void profitCalculation(){
         total_profit = 0;
        for (Movies m : Homepage.recentMovies) {
            if (Homepage.username.equalsIgnoreCase(m.getProduction_company())) {
                total_profit += m.getRevenue() - m.getBudget();
            }
        }
    }
    public void goBack(ActionEvent event)throws Exception{
        FXMLLoader loader=new FXMLLoader(getClass().getResource("productionCompanyPage.fxml"));
        root=loader.load();
        stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
        scene=new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    public void refresh(ActionEvent event) throws IOException {
        FXMLLoader loader=new FXMLLoader(getClass().getResource("totalProfit.fxml"));
        root=loader.load();
        TotalProfit totalProfit=loader.getController();
        totalProfit.total_profit(Homepage.username);
        stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
        scene=new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
