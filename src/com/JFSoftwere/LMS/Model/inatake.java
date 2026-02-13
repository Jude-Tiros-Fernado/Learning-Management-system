package com.JFSoftwere.LMS.Model;

import java.time.LocalDate;
import java.util.Date;

public class inatake {
    private String id;
    private String Intakename;
    private String ProgrameName;
    private Date startDate;



    public inatake(String id, String intakename, String programeName, Date startDate) {
        this.id = id;
        Intakename = intakename;
        ProgrameName = programeName;
        this.startDate = startDate;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public  String getIntakename() {
        return Intakename;
    }

    public void setIntakename(String intakename) {
        Intakename = intakename;
    }

    public String getProgrameName() {
        return ProgrameName;
    }

    public void setProgrameName(String programeName) {
        ProgrameName = programeName;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    @Override
    public String toString() {
        return "inatake{" +
                "id='" + id + '\'' +
                ", Intakename='" + Intakename + '\'' +
                ", ProgrameName='" + ProgrameName + '\'' +
                ", startDate=" + startDate +
                '}';
    }
}
