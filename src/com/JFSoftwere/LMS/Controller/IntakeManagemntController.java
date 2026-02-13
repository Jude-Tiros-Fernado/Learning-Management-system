package com.JFSoftwere.LMS.Controller;

import com.JFSoftwere.LMS.DB.Database;
import com.JFSoftwere.LMS.Model.Programe;
import com.JFSoftwere.LMS.Model.inatake;
import com.JFSoftwere.LMS.TableModel.intakeTM;
import com.JFSoftwere.LMS.env.StaticResource;
import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableArray;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;
import java.time.ZoneId;
import java.util.Date;
import java.util.Locale;
import java.util.Optional;

public class IntakeManagemntController {
    public AnchorPane context;
    public Button btnNewIntake;
    public TextField txtInakeId;
    public DatePicker dtpStateDate;
    public TextField txtInakeName;
    public ComboBox<String> cbxProgarame;
    public TextField txtSearch;
    public Button btnSave;
    public TableView<intakeTM> tblInatake;
    public TableColumn<intakeTM,String> colID;
    public TableColumn<intakeTM,String> colIntakeName;
    public TableColumn<intakeTM,Date> colStartDate;
    public TableColumn<intakeTM,String> colPrograme;
    public TableColumn<intakeTM,Button> colOptions;
    public Label lblCompany;
    public Label lblVersion;
    private String searchText="";

    public void initialize() {


        colID.setCellValueFactory(new PropertyValueFactory<>("id"));
        colIntakeName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colStartDate.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        colPrograme.setCellValueFactory(new PropertyValueFactory<>("programe"));
        colOptions.setCellValueFactory(new PropertyValueFactory<>("btn"));
        setDefultData();
        setIntakeId();
        setProgramesData();
        loadData(searchText);
//        txtInakeId.textProperty().addListener((observable, oldValue, newValue) -> {
//           searchText =newValue;
//           loadData(searchText);
//        });
        tblInatake.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                setDataTOForm((intakeTM)newValue);
            }
        });






    }

    private void setDataTOForm(intakeTM tm) {
        txtInakeId.setText(tm.getId());
        txtInakeName.setText(tm.getName());
        dtpStateDate.setValue(tm.getStartDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
        cbxProgarame.setValue(tm.getPrograme());
        btnSave.setText("Update");

    }

    private void loadData(String searchText) {
        ObservableList<intakeTM> data = FXCollections.observableArrayList();
        data.clear();
        for(inatake tem:Database.intakesTable){

            Button button = new Button("Delete");

            if(tem.getIntakename().toLowerCase().contains(searchText.toLowerCase())){
                data.add(new intakeTM(
                        tem.getId(),
                        tem.getIntakename(),
                        tem.getStartDate(),
                        tem.getProgrameName() ,
                        button

                ));

                button.setOnAction(event -> {
                    Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this intake?", ButtonType.YES, ButtonType.NO);
                    alert.showAndWait();
                    if (alert.getResult() == ButtonType.YES) {
                        Database.intakesTable.remove(tem);
                        new Alert(Alert.AlertType.INFORMATION, "Intake deleted").show();
                        loadData(searchText);
                        setIntakeId();

                    }
                });




            }
        }
        tblInatake.setItems(data);

    }

    private void setProgramesData() {
        ObservableList<String>pogrameObList= FXCollections.observableArrayList();
        for(Programe pro:Database.programTable){
            pogrameObList.add(
               pro.getProgrameId()+"-"+pro.getProgrameName());
        }
        cbxProgarame.setItems(pogrameObList);


    }

    private void setIntakeId() {
        if(!Database.intakesTable.isEmpty()){
            inatake lastinatake = Database.intakesTable.get(Database.intakesTable.size() - 1);
            String lastIntakeId = lastinatake.getId();
            String[] splitdata = lastIntakeId.split("-");
            int lastIdNumber = Integer.parseInt(splitdata[1]);
            int intakeNewIdNumber=lastIdNumber+1;
            txtInakeId.setText("B-"+intakeNewIdNumber);


        }else {
            txtInakeId.setText("B-1");
        }
    }

    private void setDefultData() {
        lblCompany.setText(StaticResource.getCompany());
        lblVersion.setText(StaticResource.getVersion());
    }

    public void BacktoDashBoardOnAction(ActionEvent actionEvent) throws IOException {
        String URL="/com/JFSoftwere/LMS/Viw/DashboardForm.fxml";
        setUI(URL);
    }

    public void newInatakeOnAction(ActionEvent actionEvent) {
    }

    public void setUI(String URL) throws IOException {
        Scene scene = new Scene(FXMLLoader.load(getClass().getResource(URL)));
        Stage stage =(Stage) context.getScene().getWindow();
        stage.setScene(scene);

    }

    public void SaveOnAction(ActionEvent actionEvent) {

        if (btnSave.getText().equalsIgnoreCase("Save")) {
                Database.intakesTable.add(new inatake(
                        txtInakeId.getText(),
                        txtInakeName.getText(),
                        cbxProgarame.getValue(),
                        Date.from(dtpStateDate.getValue().atStartOfDay(ZoneId.systemDefault()).toInstant())

                ));
                new Alert(Alert.AlertType.INFORMATION, "Saved Successfully").show();
                loadData(searchText);
                setIntakeId();
                setProgramesData();
                clearFields();

        }else {
            Optional<inatake> selectedIntake = Database.intakesTable.stream().filter(e -> e.getId().equals(txtInakeId.getText())).findFirst();
            if (selectedIntake.isPresent()) {
                selectedIntake.get().setIntakename(txtInakeName.getText());
                //selectedIntake.get().settoInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                selectedIntake.get().setProgrameName(cbxProgarame.getValue());
                new Alert(Alert.AlertType.INFORMATION, "Update Successfully").show();

            }
            clearFields();
            loadData(searchText);
            setIntakeId();
            btnSave.setText("Save");
        }



    }

    private void clearFields() {
        txtInakeName.clear();
        dtpStateDate.setValue(null);



    }
}
