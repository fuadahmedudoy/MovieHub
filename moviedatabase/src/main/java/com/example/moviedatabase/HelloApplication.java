package com.example.moviedatabase;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
@SuppressWarnings("unchecked")
public class HelloApplication extends Application {
    static Socket socket;
    static int port=6364;
    static RecentMovieTable recentMovieTableController;
    static MaxRevenueMovies maxRevenueMoviesController;
    static ShowAllMovies showAllMoviesController;
    static HashMap<String,String>movieTrailers=new HashMap<>();

    public void addTrailer()throws Exception{
        final String   INPUT_FILE_NAME="trailers.txt";
        BufferedReader br=new BufferedReader(new FileReader(INPUT_FILE_NAME));
        while (true){
            String data=br.readLine();
            if(data==null)break;
            String []part=data.split(",");
            movieTrailers.put(part[0].toLowerCase(),part[1]);
        }
        br.close();
    }

    @Override
    public void start(Stage stage) throws Exception, InterruptedException {
        //Image icon =new Image("D:\\JAVA FX Project part\\moviedatabase\\src\\main\\java\\com\\example\\moviedatabase\\icon.png");
        addTrailer();
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("homepage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Movie Database");
        stage.setScene(scene);
        stage.setResizable(false);
        //stage.getIcons().add(icon);
        stage.show();
        stage.setOnCloseRequest(event -> {
            event.consume();
            try {
                logout(stage);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        socket=new Socket("127.0.0.1",port);
        ClientThread clientThread=new ClientThread(socket);
        Thread t=new Thread(clientThread);
        t.join();
        t.setDaemon(true);
        t.start();
    }

    public static void main(String[] args) {
        launch();
    }


    public void logout(Stage stage) throws Exception {
        Alert alert=new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Exit");
        alert.setHeaderText("You are about to exit");
        alert.setContentText("Are you sure you want to exit?");
        if(alert.showAndWait().get()== ButtonType.OK) {
            Socket socket=new Socket("127.0.0.1",port);
            ObjectOutputStream outputStream=new ObjectOutputStream(socket.getOutputStream());
            outputStream.writeObject("EXIT");
            System.out.println("Successfully exit out");
            stage.close();
        }
    }

}
class ClientThread implements Runnable{
    Socket socket;
    ClientThread(Socket socket){
        this.socket=socket;
    }
    @Override
    public void run() {
        try {
            Homepage.recentMovies= new ArrayList<>();


            while (true) {
                //Socket socket = new Socket("127.0.0.1", HelloApplication.port);
                ObjectOutputStream outputStream = new ObjectOutputStream(socket.getOutputStream());
                outputStream.writeObject("READ");
                outputStream.writeObject(Homepage.username);
                ObjectInputStream inputStream = new ObjectInputStream(socket.getInputStream());
                List<Movies>temp= (List<Movies>) inputStream.readObject();
                if(temp.size()!=Homepage.recentMovies.size()&&Homepage.recentMovies.size()!=0) {

                    Homepage.recentMovies=temp;
                    RecentMovieTable.recent_movie();
                    if(HelloApplication.recentMovieTableController!=null){
                        HelloApplication.recentMovieTableController.Table.setItems(FXCollections.observableList(RecentMovieTable.recentMoviesList));
                    }
                    MaxRevenueMovies.max_revenue();
                    if (HelloApplication.maxRevenueMoviesController != null ) {
                        HelloApplication.maxRevenueMoviesController.Table.setItems(FXCollections.observableList(MaxRevenueMovies.maxRevenueMoviesList));
                    }
                    if(HelloApplication.showAllMoviesController!=null){
                        HelloApplication.showAllMoviesController.Table.setItems(FXCollections.observableList(Homepage.recentMovies));
                    }
                }
                else{
                    Homepage.recentMovies=temp;
                    RecentMovieTable.recent_movie();
                    MaxRevenueMovies.max_revenue();
                }
                TotalProfit.profitCalculation();

            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}