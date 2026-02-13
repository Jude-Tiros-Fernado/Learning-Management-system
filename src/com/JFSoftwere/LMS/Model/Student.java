package com.JFSoftwere.LMS.Model;

import java.time.LocalDate;
import java.util.Date;

public class Student {
    private String studentID;
    private String studentName;
    private String studentAddress;
    private Date studentDateOfBirth;

    public Student() {

    }

    public Student(String studentID, String studentName, String studentAddress, Date studentDateOfBirth) {
        this.studentID = studentID;
        this.studentName = studentName;
        this.studentAddress = studentAddress;
        this.studentDateOfBirth = studentDateOfBirth;
    }

    public String getStudentID() {
        return studentID;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentAddress() {
        return studentAddress;
    }

    public Date getStudentDateOfBirth() {
        return studentDateOfBirth;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setStudentAddress(String studentAddress) {
        this.studentAddress = studentAddress;
    }

    public void setStudentDateOfBirth(Date studentDateOfBirth) {
        this.studentDateOfBirth = studentDateOfBirth;
    }
    public String toString() {
        return "Student [studentID=" + studentID + ", studentName=" + studentName + ", studentAddress="+studentAddress+
        ",Student DOB="+studentDateOfBirth;
    }
}
