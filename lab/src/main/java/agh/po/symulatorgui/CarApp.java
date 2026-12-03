package agh.po.symulatorgui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CarApp extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("car-view.fxml"));
        primaryStage.setTitle("Car simulator");
        primaryStage.setScene(new Scene(loader.load(), 1000, 600));
        primaryStage.show();
    }
}
