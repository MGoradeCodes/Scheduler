package com.manthan.scheduler.Controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.manthan.scheduler.Models.User;
import com.manthan.scheduler.Service.UserService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DashBoardController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Label NameDisplay;

    @FXML
    void initialize() throws IOException {
        UserService userService = UserService.getInstance();
        String username = userService.getUser().getUsername();


        NameDisplay.setText(username);

    }

}
