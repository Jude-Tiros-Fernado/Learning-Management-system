package com.JFSoftwere.LMS.Model;

import java.util.Arrays;

public class Programe {
    private String programeId;
    private String programeName;
    private double programeCost;
    private String teacher;
    private String [] module;



    @Override
    public String toString() {
        return "Programe{" +
                "programeId='" + programeId + '\'' +
                ", programeName='" + programeName + '\'' +
                ", programeCost=" + programeCost +
                ", teacher='" + teacher + '\'' +
                ", module=" + Arrays.toString(module) +
                '}';
    }



    public Programe() {
    }

    public Programe(String programeName, String programeId, double programeCost, String teacher, String[] module) {
        this.programeName = programeName;
        this.programeId = programeId;
        this.programeCost = programeCost;
        this.teacher = teacher;
        this.module = module;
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

    public double getProgrameCost() {
        return programeCost;
    }

    public void setProgrameCost(double programeCost) {
        this.programeCost = programeCost;
    }

    public String getTeacher() {
        return teacher;
    }

    public void setTeacher(String teacher) {
        this.teacher = teacher;
    }

    public String[] getModule() {
        return module;
    }

    public void setModule(String[] module) {
        this.module = module;
    }

}
