package com.example.moviedatabase;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Transfermovie {
    @FXML
    Label notice;
    @FXML
    ChoiceBox<String> movieTitle;
    @FXML
    ChoiceBox<String>productionCompanyName;


    String moviename;
    String companyname;
    Stage stage;
    Scene scene;
    Parent root;

    @FXML
    void initialize(){
        List<String>name=new ArrayList<>();
        HashSet<String>set=new HashSet<>();
        for(Movies m:Homepage.recentMovies){
            name.add(m.getTitle());
            set.add(m.getProduction_company());
            movieTitle.getItems().add(m.getTitle());
        }
        movieTitle.setValue("Select Movie");;
        for(String s:Homepage.companyList){
            if(s.equalsIgnoreCase(Homepage.username)) continue;
            else productionCompanyName.getItems().add(s);
        }
       productionCompanyName.setValue("Select Company");

    }
    public void setText(){
      notice.setText("Movie Successfully Transferred");
    }

    public void transferMovie(ActionEvent event)throws Exception{
        moviename=movieTitle.getValue();
        companyname=productionCompanyName.getValue();

        if(moviename.equalsIgnoreCase("Select Movie")||companyname.equalsIgnoreCase("Select Movie")){
            notice.setText("Select a Movie or Company");
        }
        else {
            writeServer(moviename, companyname);

            refresh(event);
        }

    }
    public void writeServer(String moviename,String companyname)throws Exception{
        Socket socket=new Socket("127.0.0.1", HelloApplication.port);
        ObjectOutputStream outputStream=new ObjectOutputStream(socket.getOutputStream());
        outputStream.writeObject("WRITE");
        outputStream.writeObject(moviename);
        outputStream.writeObject(companyname);
        socket.close();
    }

    public void goBack(ActionEvent event)throws Exception{
        FXMLLoader loader=new FXMLLoader(getClass().getResource("productionCompanyPage.fxml"));
        root=loader.load();
        stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
        scene=new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void refresh(ActionEvent event)throws Exception{
        FXMLLoader loader=new FXMLLoader(getClass().getResource("transfermovie.fxml"));
        root=loader.load();
        Transfermovie transfermovie=loader.getController();
        transfermovie.setText();
        stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
        scene=new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
