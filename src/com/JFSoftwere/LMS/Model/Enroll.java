package com.JFSoftwere.LMS.Model;

public class Enroll {
    private String student;
    private String program;
    private boolean isPay;

    public Enroll() {
    }

    public Enroll(String student, String program, boolean isPay) {
        this.student = student;
        this.program = program;
        this.isPay = isPay;
    }

    public String getStudent() {
        return student;
    }

    public void setStudent(String student) {
        this.student = student;
    }

    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    public boolean isPay() {
        return isPay;
    }

    public void setPay(boolean pay) {
        isPay = pay;
    }

    @Override
    public String toString() {
        return "Enroll{" +
                "student='" + student + '\'' +
                ", program='" + program + '\'' +
                ", isPay=" + isPay +
                '}';
    }
}
