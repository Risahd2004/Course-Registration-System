package com.crs.ui;

import com.crs.enums.UserRole;
import com.crs.model.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;

public class MainController {

    @FXML private Label welcomeLabel;
    @FXML private TabPane tabPane;
    @FXML private Tab studentsTab;
    @FXML private Tab reportsTab;

    // Nested controllers injected by fx:include
    @FXML private CourseController courseViewController;
    @FXML private StudentController studentViewController;
    @FXML private EnrollmentController enrollmentViewController;
    @FXML private ReportController reportViewController;

    public void initUser(User user) {
        welcomeLabel.setText("Welcome, " + user.getFullName()
                + "  |  Role: " + user.getRole());

        // Hide admin-only tabs from students
        if (user.getRole() == UserRole.STUDENT) {
            studentsTab.setDisable(true);
            reportsTab.setDisable(true);
        }

        // Pass user context to sub-controllers
        if (enrollmentViewController != null) {
            enrollmentViewController.setCurrentUser(user);
        }
    }

    @FXML
    public void handleLogout() throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
        Scene scene = new Scene(loader.load(), 420, 340);
        Stage stage = (Stage) welcomeLabel.getScene().getWindow();
        stage.setTitle("Course Registration System – Login");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.centerOnScreen();
    }
}
