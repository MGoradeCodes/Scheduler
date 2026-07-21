package com.manthan.scheduler.Utils;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SceneManager {

    public static void switchScene(ActionEvent event, String fxml) throws IOException {
        System.out.println(SceneManager.class.getResource(fxml));
        FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource(fxml));

        Scene scene = new Scene(loader.load());

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }

}