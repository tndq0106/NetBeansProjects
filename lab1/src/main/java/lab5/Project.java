/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lab5;

/**
 *
 * @author mac
 */
import java.util.Date;
import java.util.ArrayList;

class Project{
    private String projectld;
    private Date startDate;
    private Date endDate;
    private Employee e;
    private ArrayList<Employee> listOfEmployee;

    public Project(String projectld, Date startDate, Date endDate, ArrayList<Employee> listOfEmployee){
        this.projectld = projectld;
        this.startDate = startDate;
        this.endDate = endDate;
        this.listOfEmployee = listOfEmployee;
    }

    public void setProjectld(String projectld){
        this.projectld = projectld;
    }

    public String getProjectld(){
        return projectld;
    }
    
    public void setStartDate(Date startDate){
        this.startDate = startDate;
    }

    public Date getStartDate(){
        return startDate;
    }

    public void setEndDate(Date endDate){
        this.endDate = endDate;
    }

    public Date getEndDate(){
        return endDate;
    }

    public void setListOfEmployee(ArrayList<Employee> listOfEmployee){
        this.listOfEmployee = listOfEmployee;
    }

    public ArrayList<Employee> getListOfEmployee(){
        return listOfEmployee;
    }

    public int estimateBudget() {
        int budget = 0;
        for (Employee e : listOfEmployee) {
            budget += (startDate.getTime() - endDate.getTime()) / (24 * 60 * 60 * 1000) * e.getSalaryPerHour();
        }
        return budget;
    }

    public String toString(){
        listOfEmployee.sort(null);
        String listOfEmployees = "";
        for (Employee e : listOfEmployee) {
            listOfEmployees += e.getEmployeeName() + "\n";
        }
        return listOfEmployees;
    }


}
   

