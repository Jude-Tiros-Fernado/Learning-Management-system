package com.JFSoftwere.LMS.Controller;

import com.JFSoftwere.LMS.DB.Database;
import com.JFSoftwere.LMS.Model.Enroll;
import com.JFSoftwere.LMS.Model.Programe;
import com.JFSoftwere.LMS.Model.Student;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;

public class StudentRegistrationFormController {
    public AnchorPane context;
    public TextField txtStudentID;
    public ComboBox<String> cbxPrograms;
    public ComboBox<String> ccbxStudent;
    public TextField txtSearch;
    public RadioButton ratePaid;
    public RadioButton RbtnUnpaid;
    public Button btnSave;
    private String searchText="";


    public void initialize() {
        txtSearch.textProperty().addListener((observable, oldValue, newValue) -> {
            if(newValue!=null){
                searchText=newValue;
                loadStudentData(searchText);
            }
        });
        loadProgramData();
        loadStudentData(searchText);
        //get the student in combo box
        ccbxStudent.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if(newValue!=null){
                loadStudentID(newValue);
            }
        });






    }

    private void loadStudentID(String newValue) {
        String selectStudent = newValue;
        String[] splitData = selectStudent.split(" ");
        String studentID = splitData[0];
        txtStudentID.setText(studentID);


    }

    private void loadStudentData(String searchText) {
        ObservableList<String> StudentObList = FXCollections.observableArrayList();
        for(Student student:Database.studentTable){
            if (student.getStudentName().toLowerCase().contains(searchText.toLowerCase()) || student.getStudentID().contains(searchText)){
                StudentObList.add(student.getStudentID()+" "+student.getStudentName());

            }

        }
        ccbxStudent.setItems(StudentObList);

    }

    private void loadProgramData() {
        if(!Database.programTable.isEmpty()){
        ObservableList<String> programObList = FXCollections.observableArrayList();
        programObList.clear();
        for(Programe program:Database.programTable){
            programObList.add(program.getProgrameId()+" "+program.getProgrameName());
        }
        cbxPrograms.setItems(programObList);
    }
        else{
        new Alert(Alert.AlertType.ERROR, "No programs found in the System", ButtonType.OK).show();
        }
    }


    public void BacckToDashBoardOnAction(ActionEvent actionEvent) throws IOException {

        String URL="/com/JFSoftwere/LMS/Viw/DashboardForm.fxml";
        setUI(URL);
    }

    private void setUI(String url) throws IOException {
        Scene scene = new Scene(FXMLLoader.load(getClass().getResource(url)));
        Stage stage =(Stage) context.getScene().getWindow();
        stage.setScene(scene);

    }

    public void NewStudentRegistration(ActionEvent actionEvent) {
        clearFied();
    }

    public void studentSaveOnAction(ActionEvent actionEvent) {
        boolean paid;
        if(ratePaid.isSelected()){
            paid=true;
        }else {
            paid=false;
        }
        Enroll enroll=new Enroll(
                ccbxStudent.getValue(),
                cbxPrograms.getValue(),
                paid

        );
        Database.EnrollTable.add(enroll);
        System.out.println(Database.EnrollTable.get(Database.EnrollTable.size()-1));
        new Alert(Alert.AlertType.INFORMATION,"Student Enroll Successfully",ButtonType.OK);
        clearFied();

    }

    private void clearFied() {

        txtStudentID.clear();
        txtSearch.clear();

        ccbxStudent.getSelectionModel().clearSelection();
        cbxPrograms.getSelectionModel().clearSelection();

        ratePaid.setSelected(false);
        RbtnUnpaid.setSelected(false);


    }

}
