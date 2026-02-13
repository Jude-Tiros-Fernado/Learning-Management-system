package com.JFSoftwere.LMS.TableModel;

import javafx.scene.control.Button;

import java.util.Date;

public class StudentTm {
    private String studentID;
    private String studentName;
    private String studentAddress;
    private Date studentDateOfBirth;
    private Button btn;

    @Override
    public String toString() {
        return "StudentTm{" +
                "studentID='" + studentID + '\'' +
                ", studentName='" + studentName + '\'' +
                ", studentAddress='" + studentAddress + '\'' +
                ", studentDateOfBirth=" + studentDateOfBirth +
                ", btn=" + btn +
                '}';
    }

    public StudentTm() {

    }

    public StudentTm(String studentID, String studentName, String studentAddress, Date studentDateOfBirth, Button btn) {
        this.studentID = studentID;
        this.studentName = studentName;
        this.studentAddress = studentAddress;
        this.studentDateOfBirth = studentDateOfBirth;
        this.btn = btn;
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentAddress() {
        return studentAddress;
    }

    public void setStudentAddress(String studentAddress) {
        this.studentAddress = studentAddress;
    }

    public Date getStudentDateOfBirth() {
        return studentDateOfBirth;
    }

    public void setStudentDateOfBirth(Date studentDateOfBirth) {
        this.studentDateOfBirth = studentDateOfBirth;
    }

    public Button getBtn() {
        return btn;
    }

    public void setBtn(Button btn) {
        this.btn = btn;
    }
}
