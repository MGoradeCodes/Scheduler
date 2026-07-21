package com.manthan.scheduler.Controllers;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLOutput;
import java.util.ResourceBundle;

import com.manthan.scheduler.Models.Session;
import com.manthan.scheduler.Models.User;
import com.manthan.scheduler.Service.SessionService;
import com.manthan.scheduler.Service.UserService;
import com.manthan.scheduler.Utils.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField PasswordField;

    @FXML
    private Button SignButton;

    @FXML
    private TextField UsernameField;

    @FXML
    private CheckBox checkBox;

    @FXML
    private Button loginButton;

    @FXML
    void initialize() throws IOException {
        UserService userService = UserService.getInstance();
        SignButton.setOnAction(event -> {
            try {
                SceneManager.switchScene(
                        event,
                        "/com/manthan/scheduler/Signup.fxml"
                );
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        loginButton.setOnAction(e -> {

            String username = UsernameField.getText();
            String password = PasswordField.getText();

            boolean success = userService.login(username, password);

            if (success) {
                System.out.println("Login successful");

                SessionService sessionService = new SessionService();

                Session session = new Session(
                        checkBox.isSelected(),
                        username
                );

                try {
                    sessionService.saveSession(session);
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }

                System.out.println("Session saved");

                try {
                    SceneManager.switchScene(
                            e,
                            "/com/manthan/scheduler/Dashboard.fxml"
                    );
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }

                System.out.println("Scene switched");
            }
        });



    }
}