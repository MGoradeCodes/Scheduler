package com.manthan.scheduler;

import com.manthan.scheduler.Models.Session;
import com.manthan.scheduler.Models.User;
import com.manthan.scheduler.Service.SessionService;
import com.manthan.scheduler.Service.UserService;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) throws IOException {

        SessionService sessionService = new SessionService();
        UserService userService = UserService.getInstance();

        Session session = sessionService.loadSession();

        String fxml;

        if (session.isRemember()) {

            User user = userService.getUserByUsername(
                    session.getUsername()
            );

            if (user != null) {

                userService.setUser(user);   // current logged in user
                fxml = "/com/manthan/scheduler/Dashboard.fxml";

            } else {

                fxml = "/com/manthan/scheduler/LoginDashboard.fxml";
            }

        } else {

            fxml = "/com/manthan/scheduler/LoginDashboard.fxml";
        }

        System.out.println("FXML path: " + fxml);
        System.out.println("URL: " + Main.class.getResource(fxml));
        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource(fxml)
        );
        Parent root = loader.load();
        primaryStage.setTitle("Scheduler");
        primaryStage.setScene(new Scene(root, 700 , 400));
        primaryStage.show();
    }
}
