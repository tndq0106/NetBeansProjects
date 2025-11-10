/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author mac
 */
public class Student {
    String Name;
    String studentID;
    int Englishgrade;
    
public Student(String name, String studentID, int grade ){
    this.Name = name;
    this.studentID = studentID;
    this.Englishgrade = grade;
    
    
}

public void Name(String newName){
    this.Name = newName;
}
public String getName(){
    return this.Name;
}

public void stdentID(String newstudentID){
    this.studentID=newstudentID;
}
public String getstudentID(){
    return this.studentID;
}

public void setEnglishgrade(int newEnglishgrade){
    this.Englishgrade=newEnglishgrade;
}
public int getEnglishgrade(){
    return this.Englishgrade;
}


}
