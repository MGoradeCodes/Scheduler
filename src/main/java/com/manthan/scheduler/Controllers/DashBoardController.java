package com.manthan.scheduler.Controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.manthan.scheduler.Models.Session;
import com.manthan.scheduler.Models.User;

import com.manthan.scheduler.Service.SessionService;
import com.manthan.scheduler.Service.UserService;
import com.manthan.scheduler.Utils.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class DashBoardController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button LogOutButton;

    @FXML
    private Label NameDisplay;

    @FXML
    void initialize() throws IOException {
        UserService userService = UserService.getInstance();
        SessionService sessionService = new SessionService();

        Session session = new Session();

        String username = userService.getUser().getUsername();
        LogOutButton.setOnAction(event -> {
            try {
                sessionService.saveSession(new Session()); // or however you clear the session
                SceneManager.switchScene(event, "/com/manthan/scheduler/LoginDashboard.fxml");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });


        NameDisplay.setText(username);

    }

}
