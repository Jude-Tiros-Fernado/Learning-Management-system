package com.JFSoftwere.LMS.Model;

public class modules {
    private int id;
    private String moduleName;

    public modules() {
    }

    public modules(String moduleName, int id) {
        this.moduleName = moduleName;
        this.id = id;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }
    public String toString() {
        return "module Name :"+ moduleName+" Module ID :"+ id;

    }
}
