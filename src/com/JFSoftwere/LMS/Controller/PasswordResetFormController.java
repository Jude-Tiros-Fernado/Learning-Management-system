package com.JFSoftwere.LMS.Controller;

import com.JFSoftwere.LMS.DB.Database;
import com.JFSoftwere.LMS.Model.User;
import com.JFSoftwere.LMS.Util.Security.PasswordManager;
import com.JFSoftwere.LMS.env.StaticResource;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;
import java.util.Optional;

public class PasswordResetFormController {
    public AnchorPane context;
    public PasswordField pswdNew;
    public PasswordField pswdConform;
    public Label lblCompany;
    public Label lblVersion;
    private User selctedUser;
    private String SelectedUserEmail;

    public void initialize() {
        setDefultData();
    }

    public void UserEmail(String email) {
        this.SelectedUserEmail=email;


    }

    private void setDefultData() {
        lblCompany.setText(StaticResource.getCompany());
        lblVersion.setText(StaticResource.getVersion());
    }

    public void backToEmailFormOnAction(ActionEvent actionEvent) throws IOException {
        String URL="/com/JFSoftwere/LMS/Viw/VerrifyOTP.fxml";
        setUI(URL);
    }

    public void ResetPasswordOnAction(ActionEvent actionEvent) throws IOException {
        String nPassword = pswdNew.getText().trim();
        String CPassword = pswdConform.getText().trim();

        if (nPassword.equals(CPassword)) {
            Optional<User> slectuseremil = Database.userTable.stream().filter(user -> user.getEmail().equalsIgnoreCase(SelectedUserEmail)).findFirst();
            if(slectuseremil.isPresent()){
                slectuseremil.get().setPassword(new PasswordManager().PasswordEncryption(nPassword));
                new Alert(Alert.AlertType.INFORMATION, "Password Reset Successful", ButtonType.OK).show();
                String URL="/com/JFSoftwere/LMS/Viw/LoginForm.fxml";
                setUI(URL);

            }


        }else {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Passwords do not match, please try again", ButtonType.OK);
            alert.show();
        }




    }

    private void setUI(String URL) throws IOException {
        Scene scene=new Scene(FXMLLoader.load(getClass().getResource(URL)));
        Stage stage =(Stage) context.getScene().getWindow();
        stage.setScene(scene);

    }
}
