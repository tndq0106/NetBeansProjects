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
import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class ProjectPrinter implements Runnable{
    private Project project;

    
    public Project getProject() {
        return project;
    }
    
    public ProjectPrinter(Project project) {
        this.project = project;
    }

    
    public void setProject(Project project) {
        this.project = project;
    }

    @Override
    public void run() {
        
        ArrayList<Employee> listOfEmployees = project.getListOfEmployee();
        try {
            
            SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
            
            String sDate= formatter.format(project.getStartDate());
            String eDate = formatter.format(project.getEndDate());
            String projectStr = "[Project Id:"+project.getProjectld()+" - "+"Project Duration::"+sDate+" to "+eDate+"]";
            System.out.println(projectStr);

            
            for(int i=0;i< listOfEmployees.size();i++){
                
                Employee employee = listOfEmployees.get(i);
                
                System.out.println(employee);
                
                Thread.sleep(1000);
            }
        
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
