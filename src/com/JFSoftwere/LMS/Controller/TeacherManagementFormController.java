package com.JFSoftwere.LMS.Controller;

import com.JFSoftwere.LMS.DB.Database;
import com.JFSoftwere.LMS.Model.Teacher;
import com.JFSoftwere.LMS.TableModel.TeacherTM;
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
import java.util.Optional;

public class TeacherManagementFormController {
    public AnchorPane context;
    public Button bactoDashBoard;
    public TextField txtName;
    public TextField txtId;
    public TextField txtAddress;
    public TextField txtContactNumber;
    public TextField searchTxt;
    public Button searchBtn;
    public TableView<TeacherTM> tblTeacher;
    public TableColumn<TeacherTM,String> colId;
    public TableColumn<TeacherTM,String> colName;
    public TableColumn<TeacherTM,String> colAddress;
    public TableColumn<TeacherTM,String> colContactNUmber;
    public TableColumn<TeacherTM,Button> colOption;
    public Label lblCompany;
    public Label lblVersion;
    public Button saveButton;
    private String searchTeacher="";

    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("teacherId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("teacherName"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("teacherAddress"));
        colContactNUmber.setCellValueFactory(new PropertyValueFactory<>("teacherContactNumber"));
        colOption.setCellValueFactory(new PropertyValueFactory<>("btn"));
        setDefaultValues();
        setTeacherId();
        losdTeacherTable(searchTeacher);
        searchTxt.textProperty().addListener((observable, oldValue, newValue) -> {
            losdTeacherTable(newValue);
        });
        tblTeacher.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            loadTexfiled((TeacherTM)newValue);
        });




    }

    private void losdTeacherTable(String searchTeacher) {

        ObservableList<TeacherTM> teacherData = FXCollections.observableArrayList();
        for(Teacher teacher:Database.teacherTable){   //load All teacher data for teacher instance
            if(teacher.getTeacherName().toLowerCase().contains(searchTeacher.toLowerCase())) {
                Button btn = new Button("Delete");
                //delete button on action
                btn.setOnAction((ActionEvent event) -> {
                    Alert alert = new Alert(Alert.AlertType.CONFIRMATION,"Are you want to delete this teacher?", ButtonType.YES, ButtonType.NO);
                    alert.showAndWait();
                    if(alert.getResult() == ButtonType.YES) {
                        Database.teacherTable.remove(teacher);
                        losdTeacherTable(searchTeacher);
                    }

                });



                TeacherTM teacherTM = new TeacherTM(
                        teacher.getTeacherId(),
                        teacher.getTeacherName(),
                        teacher.getTeacherAddress(),
                        teacher.getTeacherContactNumber(),
                        btn
                );
                teacherData.add(teacherTM);
            }
        }
        tblTeacher.setItems(teacherData);

    }
    private void  loadTexfiled (TeacherTM newValue) {
        txtId.setText(newValue.getTeacherId());
        txtName.setText(newValue.getTeacherName());
        txtAddress.setText(newValue.getTeacherAddress());
        txtContactNumber.setText(newValue.getTeacherContactNumber());
        saveButton.setText("Update");
    }

    private void setTeacherId() {
        if (!Database.teacherTable.isEmpty()) {
            Teacher lastTeacher = Database.teacherTable.get(Database.teacherTable.size() - 1);
            String lastteacherId = lastTeacher.getTeacherId();//t-1
            String[] splitData = lastteacherId.split("-");//([t],[4])
            String lastCharater = splitData[1];
            int lastChaterValue = Integer.parseInt(lastCharater);
            int idNumber = lastChaterValue+1;
            txtId.setText("T-"+idNumber);

        }else {
            txtId.setText("T-1");
        }
    }

    private void setDefaultValues() {
        lblCompany.setText(StaticResource.getCompany());
        lblVersion.setText(StaticResource.getVersion());
    }

    public void BackToDashBoardForm(ActionEvent actionEvent) throws IOException {
        String URL="/com/JFSoftwere/LMS/Viw/DashBoardForm.fxml";
        setUI(URL);
    }

    public void searchTeacherOnAction(ActionEvent actionEvent) {
       String searchTeacher = searchTxt.getText();
       losdTeacherTable(searchTeacher);

    }





    public void SaveOnActtion(ActionEvent actionEvent) {

        if (searchBtn.getText().equals("Update")) {
            Optional<Teacher> selectedTeacher= Database.teacherTable.stream().
                    filter(e -> e.getTeacherId().
                                    equals(txtId.getText())).findFirst();
            if (selectedTeacher.isPresent()) {
                selectedTeacher.get().setTeacherName(txtName.getText());
                selectedTeacher.get().setTeacherAddress(txtAddress.getText());
                selectedTeacher.get().setTeacherContactNumber(txtContactNumber.getText());



                new Alert(Alert.AlertType.INFORMATION,"Teacher Updated Successfully...").show();

                losdTeacherTable(searchTeacher);
                resetForm();
                return;


            }



        }
        //sve teacher part

        else {

        Teacher teacher=new Teacher(
                txtId.getText(),
                txtName.getText(),
                txtAddress.getText(),
                txtContactNumber.getText()


        );
        Database.teacherTable.add(teacher);
        Alert alert = new Alert(Alert.AlertType.INFORMATION, "Teacher Saved Successfully", ButtonType.OK);
        alert.show();
        clearTextField();
        losdTeacherTable(searchTeacher);
        setTeacherId();
        System.out.println(Database.teacherTable);
        }
        losdTeacherTable(searchTeacher);
        resetForm();
    }

    private void resetForm() {

        clearTextField();
        setTeacherId();
        saveButton.setText("Save");
        tblTeacher.getSelectionModel().clearSelection();

    }

    private void clearTextField() {
        txtName.clear();
        txtId.clear();
        txtAddress.clear();
        txtContactNumber.clear();
    }

    private void setUI(String URL) throws IOException {
        Scene scene = new Scene(FXMLLoader.load(getClass().getResource(URL)));
        Stage stage =(Stage) context.getScene().getWindow();
        stage.setScene(scene);


    }

}
