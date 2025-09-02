package com.example.moviedatabase;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
@SuppressWarnings("unchecked")
public class Homepage {
    static List<Movies> recentMovies;
    static List<String>companyList;
   static String username="";

    @FXML
    TextField productionCompany;
    @FXML
    PasswordField CompanyPassword;
    @FXML
    Label errorMessage;

    Stage stage;
    Scene scene;
    Parent root;

    public void login(ActionEvent event) throws Exception {

            username = productionCompany.getText();
            String password=CompanyPassword.getText();
            Socket socket = new Socket("127.0.0.1", HelloApplication.port);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(socket.getOutputStream());
            objectOutputStream.writeObject("USERNAME");
            objectOutputStream.writeObject(username.toLowerCase());
            objectOutputStream.writeObject(password);
            ObjectInputStream objectInputStream = new ObjectInputStream(socket.getInputStream());
            String response = (String) objectInputStream.readObject();



            if (response.equalsIgnoreCase("YES")) {
                Homepage.companyList = (List<String>) objectInputStream.readObject();
                FXMLLoader loader = new FXMLLoader(getClass().getResource("productionCompanyPage.fxml"));
                root = loader.load();
                ProductionCompanyPage CompanyPage = loader.getController();
                CompanyPage.setProductionCompanyName(username);
                stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                scene = new Scene(root);
                stage.setScene(scene);
                stage.show();
            } else {
                errorMessage.setText("Enter a valid Company or Password!");
            }

    }
}

