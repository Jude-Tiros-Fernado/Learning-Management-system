package com.JFSoftwere.LMS.Controller;

import com.JFSoftwere.LMS.DB.Database;
import com.JFSoftwere.LMS.Model.User;
import com.JFSoftwere.LMS.Util.tools.VerificationCodeGenaraor;
import com.JFSoftwere.LMS.env.StaticResource;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import javafx.beans.property.Property;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;
import java.util.Optional;
import java.util.Properties;

public class EmailVarificationFormController {
    public AnchorPane contextemailvertify;
    public Label lblCompany;
    public Label lblVersion;
    public TextField txtEmail;

    public void initialize() {
        setDefaultData();
    }

    public void BackToLogingOnAction(ActionEvent actionEvent) throws IOException {
        String URL="/com/JFSoftwere/LMS/Viw/LoginForm.fxml";
        setUI(URL);
    }

    public void SendCodeOnAction(ActionEvent actionEvent) throws IOException {

        try{
            final String fromEmail = "januaryjudefernando@gmail.com";
            final String password = "ownb scyk vvki faph";

            //get emil from user
            String toEmail = txtEmail.getText();
            //check the email is correct

            Optional<User> selectedUser = Database.userTable.stream().
                    filter(u -> u.getEmail().equals(toEmail)).
                    findFirst();

            if (selectedUser.isPresent()) {

                //get the otp code
                String OTPNumber = new VerificationCodeGenaraor().getCode();

                System.out.println("Gentared OTP"+OTPNumber);

/*
                Properties props = new Properties();
               props.put("mail.smtp.host", "smtp.gmail.com");
               props.put("mail.smtp.auth", "true");
                props.put("mail.smtp.starttls.enable", "true");
                props.put("mail.smtp.port", "587");

               Session session = Session.getInstance(props, new Authenticator() {
                   protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(fromEmail, password);
                   }
               });

               Message message;
               message = new MimeMessage(session);
               message.setFrom(new InternetAddress(fromEmail));
               message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
               message.setText("Your verification code is " + OTPNumber);

                Transport.send(message);
                System.out.println("OTP verification code sent successfully +" + toEmail);

*/
                //transfer data with two type controller form
                String URL="/com/JFSoftwere/LMS/Viw/VerrifyOTP.fxml";
                FXMLLoader loader=new FXMLLoader(getClass().getResource(URL));
                Parent root = loader.load();
                VerrifyOTPFormController controller = loader.getController();
                controller.setUserData(OTPNumber,toEmail);
                Stage stage =(Stage) contextemailvertify.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.show();



            }else {
                System.out.println("The email is not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    private void setDefaultData(){
        lblCompany.setText(StaticResource.getCompany());
        lblVersion.setText(StaticResource.getVersion());
    }
    private void setUI(String URL) throws IOException {
        Scene scene=new Scene(FXMLLoader.load(getClass().getResource(URL)));
        Stage window =(Stage) contextemailvertify.getScene().getWindow();
        window.setScene(scene);

    }
}
