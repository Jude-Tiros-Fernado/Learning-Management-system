package com.JFSoftwere.LMS.Model;

public class User {
    private String Name;
    private String Email;
    private String Password;
    private int Age;

    public User() {
    }

    public User(String name, String email, String password, int age) {
        Name = name;
        Email = email;
        Password = password;
        Age = age;
    }

    public String getName() {
        return Name;
    }

    public String getEmail() {
        return Email;
    }

    public String getPassword() {
        return Password;
    }

    public int getAge() {
        return Age;
    }

    public void setName(String name) {
        Name = name;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public void setAge(int age) {
        Age = age;
    }
    public String toString() {
        return "Name: " + Name + ", Email: " + Email + ", Password: " + Password + ", Age: " + Age;
    }
}
