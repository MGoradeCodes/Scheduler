package com.manthan.scheduler.Controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.manthan.scheduler.Service.UserService;
import com.manthan.scheduler.Utils.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class SignUpController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button BackToLogin;

    @FXML
    private TextField ConfirmPasswordField;

    @FXML
    private Button CreateAccountButton;

    @FXML
    private TextField EmailField;

    @FXML
    private TextField SignUpNameField;

    @FXML
    private TextField SignUpPasswordField;

    @FXML
    void initialize() throws IOException {
        UserService userService = UserService.getInstance();
        BackToLogin.setOnAction(event -> {
            try {
                SceneManager.switchScene(
                        event,
                        "/com/manthan/scheduler/LoginDashboard.fxml"
                );
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        CreateAccountButton.setOnAction(event -> {
            String username = SignUpNameField.getText();
            String password = SignUpPasswordField.getText();
            String confirm = ConfirmPasswordField.getText();
            if(password.equals(confirm)) {
                try {
                    boolean success = userService.signup(username, confirm);
                    if (success) {
                        System.out.println("Account created!");
                    } else {
                        System.out.println("Username already exists.");
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        });

    }

}
