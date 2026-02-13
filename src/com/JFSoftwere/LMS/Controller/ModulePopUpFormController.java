package com.JFSoftwere.LMS.Controller;

import com.JFSoftwere.LMS.Model.modules;
import com.JFSoftwere.LMS.TableModel.ModuleTM;
import com.JFSoftwere.LMS.env.StaticResource;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.AnchorPane;

public class ModulePopUpFormController {
    public AnchorPane context;
    public ListView<String> lstModules;

    public Label lblCompant;
    public Label lblVersion;



    public void initialize() {

        setDefultData();
    }

    public  void settModules(String[] modules) {
     ObservableList<String> moduleList = FXCollections.observableArrayList();

     for (String module : modules) {
         moduleList.add(module);
     }
     lstModules.setItems(moduleList);

    }



    private void setDefultData() {
        lblCompant.setText(StaticResource.getCompany());
        lblVersion.setText(StaticResource.getVersion());
    }


}
