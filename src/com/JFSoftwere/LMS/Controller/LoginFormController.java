package com.JFSoftwere.LMS.Controller;

import com.JFSoftwere.LMS.DB.Database;
import com.JFSoftwere.LMS.Model.User;
import com.JFSoftwere.LMS.Util.Security.PasswordManager;
import com.JFSoftwere.LMS.env.StaticResource;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class LoginFormController {
    public AnchorPane loginContext;
    public Label lblCompany;
    public Label lblVersion;
    public TextField txtEmail;
    public PasswordField txtPassword;

    public void initialize() {
        setDefaultData();
    }

    public void BacktoHomeOnAction(ActionEvent actionEvent) throws IOException {
        String URL="/com/JFSoftwere/LMS/Viw/WelcomeScreeForm.fxml";
        setUI(URL);
    }
    //navigate to the dashBord
    public void LoginOnAction(ActionEvent actionEvent) throws IOException {
        String email= txtEmail.getText();
        String password=txtPassword.getText();

        if(Database.userTable.isEmpty()){
            System.out.println("No users...!");
            new Alert(Alert.AlertType.INFORMATION, "No users are Registered , Please Register First ...!").show();
            return;
        }
        Optional<User> selectedUser = Database.userTable.stream().filter
                (user -> email.equals(user.getEmail())).findFirst();
        if (selectedUser.isPresent()) {


            String encryptedPassword=selectedUser.get().getPassword();

            if(new PasswordManager().checkPassword(password,encryptedPassword)){

                new Alert(Alert.AlertType.INFORMATION, "Login Successful!").show();

                String URL="/com/JFSoftwere/LMS/Viw/DashboardForm.fxml";
                setUI(URL);


            }else {

                Alert alert = new Alert(Alert.AlertType.ERROR, "Wrong Password! Try Again !!");

                alert.show();


            }



        }else
        {
            new Alert(Alert.AlertType.INFORMATION, "User Not found...!").show();
        }


    }

    public void NavigationForgotPasswordOnAction(ActionEvent actionEvent) throws IOException {
        String URL="/com/JFSoftwere/LMS/Viw/EmailVarificationForm .fxml";
        setUI(URL);
    }



    private void setDefaultData(){
        lblCompany.setText(StaticResource.getCompany());
        lblVersion.setText(StaticResource.getVersion());
    }
    private void setUI(String URL) throws IOException {
        Scene scene=new Scene(FXMLLoader.load(getClass().getResource(URL)));
        Stage window =(Stage) loginContext.getScene().getWindow();
        window.setScene(scene);

    }
}
