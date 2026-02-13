package com.JFSoftwere.LMS;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;

public class AppInitializer extends Application {
    public static void main(String[] args) {
        launch(args);
    }
    @Override
    public void start(Stage primaystage) throws Exception {
        primaystage.setScene(new Scene(FXMLLoader
                .load(Objects.requireNonNull(getClass().getResource("/com/JFSoftwere/LMS/Viw/WelcomeScreeForm.fxml")))));
        primaystage.setTitle("LMS Application");
        primaystage.setFullScreen(false);
        primaystage.setResizable(false);
        primaystage.show();
    }
}
