package com.JFSoftwere.LMS.TableModel;

import javafx.scene.control.Button;

import java.util.Date;

public class intakeTM {
    private String id;
    private String name;
    private Date startDate;
    private String programe;
    private Button btn;

    public intakeTM() {
    }

    public intakeTM(String id, String name, Date startDate, String programe, Button btn) {
        this.id = id;
        this.name = name;
        this.startDate = startDate;
        this.programe = programe;
        this.btn = btn;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public String getPrograme() {
        return programe;
    }

    public void setPrograme(String programe) {
        this.programe = programe;
    }

    public Button getBtn() {
        return btn;
    }

    public void setBtn(Button btn) {
        this.btn = btn;
    }

    @Override
    public String toString() {
        return "intakeTM{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", startDate=" + startDate +
                ", programe='" + programe + '\'' +
                ", btn=" + btn +
                '}';
    }
}
