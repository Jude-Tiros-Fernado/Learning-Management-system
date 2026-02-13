package com.JFSoftwere.LMS.Controller;

import com.JFSoftwere.LMS.env.StaticResource;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.Window;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class DashboardFormController {

    public Label lblCompany;
    public Label lblVersion;
    public Label lblDate;
    public Label lblTime;
    public AnchorPane context;


    public void initialize() {
        setDefaultData();

    }

    private void setDefaultData() {
        lblCompany.setText(new StaticResource().getCompany());
        lblVersion.setText(new StaticResource().getVersion());

        String  DateFormat = new SimpleDateFormat("yyy-MM-dd").format(new Date());

        lblDate.setText(DateFormat);

        Timeline clock = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            String TimeFormat = new SimpleDateFormat("HH-mm-ss").format(new Date());
            lblTime.setText(TimeFormat);
        }));
        clock.setCycleCount(Timeline.INDEFINITE);
        clock.play();


    }






    public void openStudentManagemntForm(ActionEvent actionEvent) throws IOException {
        String URL="/com/JFSoftwere/LMS/Viw/studentManagemnt.fxml";
        setUI(URL);

    }

    public void openTeacherManagemntForm(ActionEvent actionEvent) throws IOException {
        String URL="/com/JFSoftwere/LMS/Viw/TeacherManagement.fxml";
        setUI(URL);
    }

    public void InatakeManagemntForm(ActionEvent actionEvent) throws IOException {
        String URL="/com/JFSoftwere/LMS/Viw/intakeManagemnt.fxml";
        setUI(URL);
    }

    public void proGrameManagentForm(ActionEvent actionEvent) throws IOException {
        String URL="/com/JFSoftwere/LMS/Viw/programeManagementForm.fxml";
        setUI(URL);
    }

    public void StudentRegistrationForm(ActionEvent actionEvent) throws IOException {
        String URL="/com/JFSoftwere/LMS/Viw/studentRegistrationForm.fxml";
        setUI(URL);

    }

    public void logOutOnAction(ActionEvent actionEvent) throws IOException {
        String URL="/com/JFSoftwere/LMS/Viw/LoginForm.fxml";
        setUI(URL);




    }
    private void setUI(String URL) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(URL));
        Parent root = loader.load();
        Scene scene = new Scene(root);
        Stage stage =(Stage) context.getScene().getWindow();
        stage.setScene(scene);

    }
}

