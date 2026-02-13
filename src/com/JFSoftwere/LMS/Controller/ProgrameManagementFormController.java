package com.JFSoftwere.LMS.Controller;

import com.JFSoftwere.LMS.DB.Database;
import com.JFSoftwere.LMS.Model.Programe;
import com.JFSoftwere.LMS.Model.Teacher;
import com.JFSoftwere.LMS.Model.modules;
import com.JFSoftwere.LMS.TableModel.ModuleTM;
import com.JFSoftwere.LMS.TableModel.ProgrameTM;
import com.JFSoftwere.LMS.TableModel.TeacherTM;
import com.JFSoftwere.LMS.env.StaticResource;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Optional;

public class ProgrameManagementFormController {

    public TableView<ModuleTM> moduleTable;
    ArrayList<modules> modList=new ArrayList<>();

    public AnchorPane context;
    public Button BackBtn;
    public Button addProgramBtn;
    public TextField tetragramId;
    public TextField txtprogrameName;
    public TextField txtProgrameCost;
    public TextField txtSearchModules;
    public ComboBox<String> cbxTeacher;
    public TableColumn<ModuleTM,Integer> colId;
    public TableColumn<ModuleTM,String> colModuleName;
    public TableColumn<ModuleTM,Button> colRemove;
    public TableColumn<ProgrameTM,String> colprogrameId;
    public TableColumn<ProgrameTM,String> colProgrameName;
    public TableColumn<ProgrameTM,String> colTeacher;
    public TableColumn<ProgrameTM,Button> colModules;
    public TableColumn<ProgrameTM,Double> colCost;
    public TableColumn<ProgrameTM,Button> colProgrameOptions;
    public TextField txtSearchPrograme;
    public Button btnSave;
    public Label lblcompany;
    public Label lblversion;
    public TableView<ProgrameTM> programeTable;
    private String serachText="";

    public void initialize() {
        setDefultData();
        setProgramId();
        loadProgramData(serachText);
        colId.setCellValueFactory(new PropertyValueFactory<>("moduleId"));
        colModuleName.setCellValueFactory(new PropertyValueFactory<>("moduleName"));
        colRemove.setCellValueFactory(new PropertyValueFactory<>("btn"));
        colTeacher.setCellValueFactory(new PropertyValueFactory<>("teacherName"));
        colprogrameId.setCellValueFactory(new PropertyValueFactory<>("programeId"));
        colProgrameName.setCellValueFactory(new PropertyValueFactory<>("programeName"));
        colTeacher.setCellValueFactory(new PropertyValueFactory<>("TeacherName"));
        colModules.setCellValueFactory(new PropertyValueFactory<>("showButton"));
        colCost.setCellValueFactory(new PropertyValueFactory<>("programCost"));
        colProgrameOptions.setCellValueFactory(new PropertyValueFactory<>("btn"));
        programeTable.getSelectionModel().
                selectedItemProperty().
                addListener((observable, oldValue, newValue)->{
           if (newValue != null) {
                setData((ProgrameTM)newValue);
           }
        });
        txtSearchPrograme.textProperty().addListener((observable, oldValue, newValue) -> {
            serachText=newValue;
            loadProgramData(serachText);
        });


    }

    private void setData(ProgrameTM tm) {
        btnSave.setText("Update");
        tetragramId.setText(tm.getProgrameId());
        txtprogrameName.setText(tm.getProgrameName());
        txtProgrameCost.setText(Double.toString(tm.getProgramCost()));
        cbxTeacher.setValue(tm.getTeacherName());

    }

    private void loadProgramData(String serachText) {
        ObservableList<ProgrameTM> programsObList = FXCollections.observableArrayList();
        for(Programe program:Database.programTable) {
            if (program.getProgrameName().toLowerCase().contains(serachText.toLowerCase())) {
                Button showbtn = new Button("Show Modules");
                Button deletebtn = new Button("Delete");
                programsObList.add(new ProgrameTM(
                        program.getProgrameId(),
                        program.getProgrameName(),
                        program.getTeacher(),
                        showbtn,
                        program.getProgrameCost(),
                        deletebtn


                ));


                deletebtn.setOnAction((ActionEvent e) -> {
                    Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                            "Are you sure you want to delete this program?", ButtonType.YES, ButtonType.NO);
                    alert.showAndWait();
                    if (alert.getResult() == ButtonType.YES) {
                        Database.programTable.remove(program);
                        loadProgramData(serachText);
                        setProgramId();
                        new Alert(Alert.AlertType.INFORMATION, "Program Deleted Successfully").show();
                    }
                });


                showbtn.setOnAction((ActionEvent e) -> {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/JFSoftwere/LMS/Viw/modulePopUp.fxml"));

                        Parent load = loader.load();

                        //get the conroller of pop up
                        ModulePopUpFormController controller = loader.getController();

                        controller.settModules(program.getModule());

                        Stage stage = new Stage();
                        stage.setScene(new Scene(load));
                        stage.show();

                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }

                });


            }
        }

        programeTable.setItems(programsObList);

    }

    private void setProgramId() {
        if(!Database.programTable.isEmpty()){
            Programe lastProgram = Database.programTable.get(Database.programTable.size() - 1);
            String lastProgrameId = lastProgram.getProgrameId();
            String[] lastCharaters = lastProgrameId.split("-");
            String lastCharater = lastCharaters[1];
            int lastCharaterValue=Integer.parseInt(lastCharater)+1;
            String newProgrameID = "P-"+lastCharaterValue;
            tetragramId.setText(newProgrameID);

        }else {
            tetragramId.setText("P-1");
        }
    }

    private void setDefultData() {
        lblcompany.setText(StaticResource.getCompany());
        lblversion.setText(StaticResource.getVersion());
        // add data for combo box
        cbxTeacher.getItems().clear();
        for(Teacher teacher:Database.teacherTable){
            cbxTeacher.getItems().add(teacher.getTeacherName().trim()+" -"+teacher.getTeacherId());
        }
    }

    public void BackToDashBoardOnAction(ActionEvent actionEvent) throws IOException {
        String URL="/com/JFSoftwere/LMS/Viw/DashboardForm.fxml";
        setUI(URL);
    }

    private void setUI(String URL) throws IOException {
        Scene scene = new Scene(FXMLLoader.load(getClass().getResource(URL)));
        Stage stage =(Stage) context.getScene().getWindow();
        stage.setScene(scene);
    }

    public void addProgrameOnAction(ActionEvent actionEvent) {
        txtprogrameName.clear();
        txtProgrameCost.clear();
        txtSearchModules.clear();
        moduleTable.getItems().clear();
        cbxTeacher.setValue("Teachers");

    }

    public void prorameSaveOnActions(ActionEvent actionEvent) {
        String [] modules=new String[modList.size()];
        for(int i=0;i<modList.size();i++){
            modules[i]=modList.get(i).getModuleName();
        }
        if(btnSave.getText().equals("Save")){
            Database.programTable.add(new Programe(
               txtprogrameName.getText(),
               tetragramId.getText(),
               Double.parseDouble(txtProgrameCost.getText()),
               cbxTeacher.getValue(),
               modules
            ));

            setProgramId();
            new Alert(Alert.AlertType.INFORMATION,"Program Saved Successfully").show();
            clearFields();
            loadProgramData(serachText);

        }else {
            Optional<Programe> selectedPrograme = Database.programTable.stream().filter(e -> e.getProgrameId().equals(tetragramId.getText())).findFirst();
            if(selectedPrograme.isPresent()){
                selectedPrograme.get().setProgrameName(txtprogrameName.getText());
                selectedPrograme.get().setProgrameCost(Double.parseDouble(txtProgrameCost.getText()));
                selectedPrograme.get().setTeacher(cbxTeacher.getValue());
                new Alert(Alert.AlertType.INFORMATION,"Program Updated Successfully").show();
                loadProgramData(serachText);
                clearFields();
                btnSave.setText("Save");

            }


        }


    }
    private void clearFields() {
        txtprogrameName.clear();
        txtProgrameCost.clear();
        txtSearchModules.clear();
        moduleTable.getItems().clear();
        modList.clear();
        cbxTeacher.setValue("Teachers");
    }

    public void moduleAddTableOnAction(ActionEvent actionEvent) {
        if (txtSearchModules.getText().equals(null))
            return;

        modList.add(new modules(txtSearchModules.getText(),setModuleId()));
        setModuleTable();
        txtSearchModules.clear();






    }

    private void setModuleTable() {
        ObservableList<ModuleTM> moduleList = FXCollections.observableArrayList();
        for(modules module:modList){
            Button btn=new Button("Delete");
            ModuleTM moduleTM=new ModuleTM(
                    module.getId(),
                    module.getModuleName(),
                    btn
            );
            moduleList.add(moduleTM);

            btn.setOnAction((ActionEvent event) -> {
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                        "Are you sure you want to delete this module?", ButtonType.YES,ButtonType.NO);
                alert.showAndWait();
                if(alert.getResult() == ButtonType.YES){
                    modList.remove(module);
                    setModuleTable();
                }


            });

        }
        moduleTable.setItems(moduleList);




    }

    private int setModuleId() {
        if (modList.isEmpty()) {
            return 1;
        } else {
            modules lastmodule = modList.get(modList.size() - 1);
            int lastModuleid = lastmodule.getId();
            int newModuleid = lastModuleid + 1;
            return newModuleid;
        }
    }
}
