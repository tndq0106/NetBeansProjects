package mid;

import mid.Student;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author mac
 */

import java.util.Scanner;


public class TestStudent {
    
    public static void main(String[]args) {
                Student s = new Student();
		Scanner sc = new Scanner(System.in);
                System.out.println("Name: " );
                s.setName (sc.nextLine());
                System.out.println("Age: ");
                s.setAge (sc.nextInt());
		
        }
}