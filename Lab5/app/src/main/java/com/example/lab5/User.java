package com.example.lab5;

public abstract class User {
    protected String nameUser;
    protected String studentID;

    public String getNameUser() { return nameUser; }
    public void setNameUser(String nameUser) { this.nameUser = nameUser; }

    public String getStudentID() { return studentID; }
    public void setStudentID(String studentID) { this.studentID = studentID; }

    public abstract void takeNote();
}
