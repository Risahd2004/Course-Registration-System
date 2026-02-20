package com.crs.ui;

import com.crs.model.User;
import com.crs.service.AuthService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    private final AuthService authService = new AuthService();

    @FXML
    public void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Please enter username and password.");
            return;
        }

        try {
            User user = authService.login(username, password);
            openMainWindow(user);
        } catch (Exception e) {
            errorLabel.setText(e.getMessage());
        }
    }

    private void openMainWindow(User user) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/main.fxml"));
        Scene scene = new Scene(loader.load(), 1000, 680);
        MainController controller = loader.getController();
        controller.initUser(user);

        Stage stage = (Stage) usernameField.getScene().getWindow();
        stage.setTitle("Course Registration System – " + user.getDashboardTitle());
        stage.setScene(scene);
        stage.setResizable(true);
        stage.centerOnScreen();
    }
}
