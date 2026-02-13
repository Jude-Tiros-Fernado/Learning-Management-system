package com.JFSoftwere.LMS.Controller;

import com.JFSoftwere.LMS.DB.Database;
import com.JFSoftwere.LMS.Model.Student;
import com.JFSoftwere.LMS.TableModel.StudentTm;
import com.JFSoftwere.LMS.env.StaticResource;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.Locale;
import java.util.Optional;

public class studentManagemntController {
    public Label lblCompany;
    public Label lblVersion;
    public AnchorPane context;
    public TextField txtSearchStudent;
    public Button btnSave;
    public TextField txtStudentId;
    public TextField txtName;
    public TextField txtAddress;
    public DatePicker txtDateOfBirth;
    public TableView<StudentTm> tblStudents;
    public TableColumn<StudentTm,String> colId;
    public TableColumn<StudentTm,String> colName;
    public TableColumn<StudentTm,String> colAddress;
    public TableColumn<StudentTm,Date> colDob;
    public TableColumn<StudentTm,Button> colOptions;
    private String searchTxt="";

    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("studentID"));
        colName.setCellValueFactory(new PropertyValueFactory<>("studentName"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("studentAddress"));
        colDob.setCellValueFactory(new PropertyValueFactory<>("studentDateOfBirth"));
        colOptions.setCellValueFactory(new PropertyValueFactory<>("btn"));
        setDefaultValues();
        setStudentId();
        txtSearchStudent.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue!=null) {
                this.searchTxt = newValue;
                setStudentData(searchTxt);
            }
        });
        tblStudents.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue!=null) {
                loadData((StudentTm)newValue);
            }
        });



    }

    private void loadData(StudentTm newValue) {
        txtStudentId.setText(newValue.getStudentID());
        txtName.setText(newValue.getStudentName());
        txtAddress.setText(newValue.getStudentAddress());
        //txtDateOfBirth.setValue(convertDateToLocalDate(newValue.getStudentDateOfBirth()));
        btnSave.setText("Update");

    }

    private void setStudentData(String searchTxt) {

        ObservableList<StudentTm> studentsData = FXCollections.observableArrayList();



        for(Student students:Database.studentTable) {
            if (students.getStudentID().contains(searchTxt)) {
                Button btn = new Button("Delete");
                StudentTm studentTm = new StudentTm(
                        students.getStudentID(),
                        students.getStudentName(),
                        students.getStudentAddress(),
                        students.getStudentDateOfBirth(),
                        btn
                );
                btn.setOnAction((ActionEvent event) -> {
                    Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                            "Are you sure you want to delete this student?", ButtonType.YES, ButtonType.NO);
                    alert.showAndWait();
                    if (alert.getResult() == ButtonType.YES) {
                        Database.studentTable.remove(students);
                        setStudentData(searchTxt);
                        setStudentId();
                        new Alert(Alert.AlertType.INFORMATION, "Student Deleted Successfully").show();


                    }
                });
                studentsData.add(studentTm);


            }
            tblStudents.setItems(studentsData);
        }


    }



    private void setStudentId() {
        if(!Database.studentTable.isEmpty()){
            Student lastStudent = Database.studentTable.get(Database.studentTable.size() - 1);
            String laststudentID = lastStudent.getStudentID();
            String[] splitData = laststudentID.split("-");
            String lastChater = splitData[1];
            int lastStudentintValue = Integer.parseInt(lastChater);
            int newStudentINTValue = lastStudentintValue+1;
            String newStudentID = "S-"+newStudentINTValue;
            txtStudentId.setText(newStudentID);
        }else {
            txtStudentId.setText("S-1");
        }
    }

    public void backtoDashboardOnAction(ActionEvent actionEvent) throws IOException {
        String URL="/com/JFSoftwere/LMS/Viw/DashboardForm.fxml";
        setUI(URL);

    }

    public void studentSaveOnAction(ActionEvent actionEvent) {
        //get the date from date picker
        Date selectedDate = convertDate(txtDateOfBirth.getValue());

        //update Students

        if (btnSave.getText().equals("Update")) {
            for (Student std : Database.studentTable) {
                if (std.getStudentID().equals(txtStudentId.getText())) {
                    std.setStudentID(txtStudentId.getText());
                    std.setStudentName(txtName.getText());
                    std.setStudentAddress(txtAddress.getText());
                    //std.getStudentDateOfBirth(selectedDate);
                    new Alert(Alert.AlertType.INFORMATION, "Student Updated Successfully").show();
                    setStudentData(searchTxt);
                    break;
                }else {
                    new Alert(Alert.AlertType.INFORMATION, "Student ID Does Not Match").show();
                }
            }
        }
        //save logics
        else {


            Student student = new Student(
                    txtStudentId.getText(),
                    txtName.getText(),
                    txtAddress.getText(),
                    Date.from(txtDateOfBirth.getValue().atStartOfDay(ZoneId.systemDefault()).toInstant())
            );
            Database.studentTable.add(student);
            System.out.println(student.toString());
            setStudentData(searchTxt);
            setStudentId();
            new Alert(Alert.AlertType.INFORMATION, "Student Saved Successfully", ButtonType.OK).show();
            clearFields();


        }
    }

    private Date convertDate(java.time.LocalDate localDate) {
        return (localDate == null) ? null : java.sql.Date.valueOf(localDate);
    }

    private void clearFields() {
        txtName.clear();
        txtAddress.clear();
        txtDateOfBirth.setValue(null);
    }
    private void  setDefaultValues() {
        lblCompany.setText(StaticResource.getCompany());
        lblVersion.setText(StaticResource.getVersion());
    }
    private void setUI(String URL) throws IOException {
        Scene scene=new Scene(FXMLLoader.load(getClass().getResource(URL)));
        Stage stage =(Stage) context.getScene().getWindow();
        stage.setScene(scene);

    }
    private java.time.LocalDate convertDateToLocalDate(Date dateToConvert) {
        if (dateToConvert == null) return null;
        return new java.sql.Date(dateToConvert.getTime()).toLocalDate();
    }




}
