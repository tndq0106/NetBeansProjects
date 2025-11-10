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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;

public class Main {

	public static void main(String[] args) {
		int _2021 = 2021 - 1900;
        Employee Jane = new Employee("1", "Jane", 15, 1, 3);
        Employee Ane = new Employee("2", "Ane", 17, 4, 3);
        Employee ne = new Employee("3", "Ne", 23, 1, 2);
        Employee E = new Employee("4", "E", 04, 1, 4);

        ArrayList<Employee> employee1 = new ArrayList<>(Arrays.asList(Jane, Ane));
        ArrayList<Employee> employee2 = new ArrayList<>(Arrays.asList(ne, E));

        Project project1 = new Project("1501",
                new Date(_2021, Calendar.OCTOBER, 17),
                new Date(_2021, Calendar.NOVEMBER, 15),
                employee1);

        Project project2 = new Project("1502",
                new Date(_2021, Calendar.OCTOBER, 17),
                new Date(_2021, Calendar.JANUARY, 23),
                employee2);

        new ProjectPrinter(project1).run();
        new ProjectPrinter(project2).run();
    }
}