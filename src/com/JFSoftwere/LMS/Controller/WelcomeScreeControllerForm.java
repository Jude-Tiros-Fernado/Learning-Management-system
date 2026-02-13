package com.JFSoftwere.LMS.Controller;

import com.JFSoftwere.LMS.env.StaticResource;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;
import java.net.URL;

public class WelcomeScreeControllerForm {
    public ImageView contectWelcome;
    public Label lblCompany;
    public Label lblVersion;
    public AnchorPane contextWelcome;


    public void initialize() {
        setDefaultData();

    }

    public void loginOnAction(ActionEvent actionEvent) throws IOException {
        String URL="/com/JFSoftwere/LMS/Viw/LoginForm.fxml";
        setUI(URL);





    }

    public void singUpOnAction(ActionEvent actionEvent) throws IOException {
        String URL="/com/JFSoftwere/LMS/Viw/SingUpForm.fxml";
        setUI(URL);
    }

    private void setDefaultData(){
        lblCompany.setText(StaticResource.getCompany());
        lblVersion.setText(StaticResource.getVersion());
    }
    private void setUI(String URL) throws IOException {
        Scene scene=new Scene(FXMLLoader.load(getClass().getResource(URL)));
        Stage window =(Stage) contextWelcome.getScene().getWindow();
        window.setScene(scene);

    }
}
