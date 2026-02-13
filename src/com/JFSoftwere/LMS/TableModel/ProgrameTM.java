package com.JFSoftwere.LMS.TableModel;

import javafx.scene.control.Button;

public class ProgrameTM {
    private String programeId;
    private String programeName;
    private String TeacherName;
    private Button showButton;
    private double programCost;
    private Button btn;

    public ProgrameTM() {
    }

    public ProgrameTM(String programeId, String programeName, String teacherName, Button showButton, double programCost, Button btn) {
        this.programeId = programeId;
        this.programeName = programeName;
        TeacherName = teacherName;
        this.showButton = showButton;
        this.programCost = programCost;
        this.btn = btn;
    }

    public String getProgrameId() {
        return programeId;
    }

    public void setProgrameId(String programeId) {
        this.programeId = programeId;
    }

    public String getProgrameName() {
        return programeName;
    }

    public void setProgrameName(String programeName) {
        this.programeName = programeName;
    }

    public String getTeacherName() {
        return TeacherName;
    }

    public void setTeacherName(String teacherName) {
        TeacherName = teacherName;
    }

    public Button getShowButton() {
        return showButton;
    }

    public void setShowButton(Button showButton) {
        this.showButton = showButton;
    }

    public double getProgramCost() {
        return programCost;
    }

    public void setProgramCost(double programCost) {
        this.programCost = programCost;
    }

    public Button getBtn() {
        return btn;
    }

    public void setBtn(Button btn) {
        this.btn = btn;
    }
}
