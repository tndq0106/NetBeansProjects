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
public class Employee implements Comparable<Employee> {
    private String employeeld;
    private String employeeName;
    private Integer salaryPerHour;
    private int noOfLeavingDay;
    private int noOfTravelDay;

    public Employee(String employeeld, String employeeName, int salaryPerHour, int noOfLeavingDay, int noOfTravelDay) {
        this.employeeld = employeeld;
        this.employeeName = employeeName;
        this.salaryPerHour = salaryPerHour;
        this.noOfLeavingDay = noOfLeavingDay;
        this.noOfTravelDay = noOfTravelDay;
    }

    public void setEmployeeld(String employeeld) {
        this.employeeld = employeeld;
    }

    public String getEmployeeld() {
        return employeeld;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setSalaryPerHour(int salaryPerHour) {
        this.salaryPerHour = salaryPerHour;
    }

    public int getSalaryPerHour() {
        return salaryPerHour;
    }

    public void setNoOfLeavingDay(int noOfLeavingDay) {
        this.noOfLeavingDay = noOfLeavingDay;
    }

    public int getNoOfLeavingDay() {
        return noOfLeavingDay;
    }

    public void setNoOfTravelDay(int noOfTravelDay) {
        this.noOfTravelDay = noOfTravelDay;
    }

    public int getNoOfTravelDay() {
        return noOfTravelDay;
    }

    public int calculateWeeklySalary() {
        return salaryPerHour * 8 * (5 - noOfLeavingDay + noOfTravelDay / 2);
    }

    @Override
    public int compareTo(Employee e) {
        if (this.getNoOfTravelDay() > e.getNoOfTravelDay()) {
            return -1;
        }
        if (this.getNoOfTravelDay() == e.getNoOfLeavingDay()) {
            if (this.getNoOfLeavingDay() < e.getNoOfTravelDay()) {
                return -1;
            }
            if (this.getNoOfLeavingDay() > e.getNoOfLeavingDay()) {
                return 1;
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    @Override
    public String toString() {
        return "[ Name: " + employeeName + "- Salary Per Hour: " + salaryPerHour + "- Weekly Salary: "
                + calculateWeeklySalary() +"]";
    }

}

