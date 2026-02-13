package com.JFSoftwere.LMS.Controller;

import com.JFSoftwere.LMS.DB.Database;
import com.JFSoftwere.LMS.Model.User;
import com.JFSoftwere.LMS.Util.Security.PasswordManager;
import com.JFSoftwere.LMS.env.StaticResource;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;

public class SingUpFormController {

    public AnchorPane context;
    public Label lblCompany;
    public Label lblVersion;
    public TextField txtName;
    public TextField txtAge;
    public TextField txtEmail;
    public PasswordField txtPassword;

    public void initialize() {
        loadStaticData();
    }

    private void loadStaticData() {
        lblCompany.setText(StaticResource.getCompany());
        lblVersion.setText(StaticResource.getVersion());
    }

    public void backToWelcomeFormOnAction(ActionEvent actionEvent) throws IOException {
        String URL="/com/JFSoftwere/LMS/Viw/WelcomeScreeForm.fxml";
        SetUi(URL);

    }



    public void navigateToLogingFormOnAction(ActionEvent actionEvent) throws IOException {
        String URL="/com/JFSoftwere/LMS/Viw/LoginForm.fxml";
        SetUi(URL);
    }

    private void SetUi(String URL) throws IOException {
        Scene sene = new Scene(FXMLLoader.load(getClass().getResource(URL)));
        Stage stage =(Stage) context.getScene().getWindow();
        stage.setScene(sene);

    }
    //navigate to singUpForm
    public void singUpFormOnAction(ActionEvent actionEvent) throws IOException {
        String fullName=txtName.getText().trim();
        int Age=Integer.parseInt(txtAge.getText());
        String Email =txtEmail.getText();
        String Password=new PasswordManager().PasswordEncryption(txtPassword.getText());

        boolean emilExists=Database.userTable.stream().anyMatch(user -> user.getEmail().equals(Email));

        if (emilExists) {
            new Alert(Alert.AlertType.ERROR, "Email already exists!").show();
        }
        else {

            User user = new User(fullName, Email, Password, Age);
            Database.userTable.add(user);
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "User Register successfully !", ButtonType.OK);
            alert.show();
            System.out.println(user.toString());
        }

        String URL="/com/JFSoftwere/LMS/Viw/LoginForm.fxml";
        SetUi(URL);


    }
}
