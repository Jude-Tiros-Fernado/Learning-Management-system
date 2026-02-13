package com.JFSoftwere.LMS.Controller;

import com.JFSoftwere.LMS.Model.User;
import com.JFSoftwere.LMS.env.StaticResource;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;
import java.net.URL;

public class VerrifyOTPFormController {
    public AnchorPane contextValidateOTP;
    public Label lblCompany;
    public TextField txtOTP;
    public Label lblVersion;
    public Label lblUseEmail;
    private String email;
    private int otp;

    public void initialize() {
        loadStaticData();



    }



    private void loadStaticData() {
        lblCompany.setText( StaticResource.getCompany());
        lblVersion.setText( StaticResource.getVersion());
    }

    public void setUserData(String verrificationCode,String email) {
        this.email = email;
        this.otp = Integer.parseInt(verrificationCode);
        lblUseEmail.setText(email);



    }

    public void VerifyOTPOnAction(ActionEvent actionEvent) throws IOException {
        // check the user entered otp is correct
        if (otp ==Integer.parseInt(txtOTP.getText())) {
            Alert alert1 = new Alert(Alert.AlertType.INFORMATION,"OTP IS Matched");
            alert1.show();
            System.out.println("OTP is correct");
            FXMLLoader load=new FXMLLoader(getClass().getResource("/com/JFSoftwere/LMS/Viw/PasswordResetForm.fxml"));
            Parent root = load.load();
            PasswordResetFormController controller = load.getController();
            controller.UserEmail(email);
            Stage stage =(Stage) contextValidateOTP.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();


        }else {
            Alert alert2 = new Alert(Alert.AlertType.ERROR, "OTP is incorrect");
            alert2.show();
            System.out.println("OTP is incorrect");
            return;
        }









    }

    //navigate to previous Window
    public void changeEmailOnAction(ActionEvent actionEvent) throws IOException {
        String URL  = "/com/JFSoftwere/LMS/Viw/EmailVarificationForm .fxml";
        setUI(URL);
    }

    public void backToEmailVarificationFormOnAction(ActionEvent actionEvent) throws IOException {
        String URL  = "/com/JFSoftwere/LMS/Viw/EmailVarificationForm .fxml";
        setUI(URL);


    }
    private void setUI(String URL) throws IOException {
        Scene scene =new Scene(FXMLLoader.load(getClass().getResource(URL)));
        Stage stage =(Stage) contextValidateOTP.getScene().getWindow();
        stage.setScene(scene);


    }


}
