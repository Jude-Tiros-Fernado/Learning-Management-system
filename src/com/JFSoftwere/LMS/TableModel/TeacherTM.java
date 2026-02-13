package com.JFSoftwere.LMS.TableModel;

import javafx.scene.control.Button;

public class TeacherTM {
    private String teacherId;
    private String teacherName;
    private String teacherAddress;
    private String teacherContactNumber;
    private Button btn;

    @Override
    public String toString() {
        return "TeacherTM{" +
                "teacherId='" + teacherId + '\'' +
                ", teacherName='" + teacherName + '\'' +
                ", teacherAddress='" + teacherAddress + '\'' +
                ", teacherContactNumber='" + teacherContactNumber + '\'' +
                ", btn=" + btn +
                '}';
    }

    public TeacherTM() {

    }

    public TeacherTM(String teacherId, String teacherName, String teacherAddress, String teacherContactNumber, Button btn) {
        this.teacherId = teacherId;
        this.teacherName = teacherName;
        this.teacherAddress = teacherAddress;
        this.teacherContactNumber = teacherContactNumber;
        this.btn = btn;
    }

    public String getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public String getTeacherAddress() {
        return teacherAddress;
    }

    public void setTeacherAddress(String teacherAddress) {
        this.teacherAddress = teacherAddress;
    }

    public String getTeacherContactNumber() {
        return teacherContactNumber;
    }

    public void setTeacherContactNumber(String teacherContactNumber) {
        this.teacherContactNumber = teacherContactNumber;
    }

    public Button getBtn() {
        return btn;
    }

    public void setBtn(Button btn) {
        this.btn = btn;
    }
}
