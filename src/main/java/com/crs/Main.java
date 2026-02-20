package com.crs;

import com.crs.service.AuthService;
import com.crs.util.HibernateUtil;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Seed default admin on first run
        seedDefaultAdmin();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
        Scene scene = new Scene(loader.load(), 420, 340);
        primaryStage.setTitle("Course Registration System – Login");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    @Override
    public void stop() {
        HibernateUtil.shutdown();
    }

    private void seedDefaultAdmin() {
        try {
            AuthService authService = new AuthService();
            authService.registerAdmin("admin", "admin123", "System Administrator",
                    "admin@institute.edu", "ADM-001");
            System.out.println("Default admin created: admin / admin123");
        } catch (Exception e) {
            // Already exists – ignore
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
