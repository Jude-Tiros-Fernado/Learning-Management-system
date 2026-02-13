package com.JFSoftwere.LMS.env;

import com.JFSoftwere.LMS.Controller.WelcomeScreeControllerForm;

public class StaticResource {
    private final static String version = "Version : 1.0.0";
    private final static String company = "Company : JFSoftwere";


    public static String getVersion() {
        return version;
    }
    public static String getCompany() {
        return company;
    }
}
