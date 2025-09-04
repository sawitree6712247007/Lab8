package com.example.mylab5;

import java.util.List;

public class ChecklistUser extends User{
    List<String> stuDentID;
    //getter method
    public List<String> getstuDentID(){
        return stuDentID;

    }



    //setter method
    public void setstuDentID(List<String> inputID){
        this.stuDentID =stuDentID ;

    }

    //mrthod
    public String getSummary(){
        return name+":("+stuDentID+")";



    }




}