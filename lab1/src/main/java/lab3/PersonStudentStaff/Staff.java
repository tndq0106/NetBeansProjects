/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lab3.PersonStudentStaff;

/**
 *
 * @author mac
 */
public class Staff extends Person {
    private String school;
    private double pay;

    public Staff(String name, String address, String school, double pay){
        super(name, address);
        setSchool(school);
        setPay(pay);
    }

    public String getSchool() {
        return school;
    }
    public void setSchool(String school) {
        this.school = school;
    }

    public double getPay() {
        return pay;
    }
    public void setPay(double pay) {
        this.pay = pay;
    }

    public String toString(){
        return String.format("Staff[%s,school=%s,pay=%.2f",super.toString(), getSchool(), getPay());
    }
}
