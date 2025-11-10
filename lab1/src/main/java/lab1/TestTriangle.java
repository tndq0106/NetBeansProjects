/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lab1;

/**
 *
 * @author mac
 */
public class TestTriangle {

    public static void main(String[] args) 

    {

        Triangle t1 = new Triangle(3, 4, 5); 

        System.out.print("This is ");

        System.out.println(
                t1.verify() + " with sides as " + t1.getSideA() + " " + t1.getSideB() + " " + t1.getSideC() + " ");

        Triangle t2 = new Triangle(4, 4, 5); 

        System.out.print("This is ");

        System.out.println(
                t2.verify() + " with sides as " + t2.getSideA() + " " + t2.getSideB() + " " + t2.getSideC() + " ");

        Triangle t3 = new Triangle(5, 5, 5); 
        System.out.print("This is ");

        System.out.println(
                t3.verify() + " with sides as " + t3.getSideA() + " " + t3.getSideB() + " " + t3.getSideC() + " ");

        Triangle t4 = new Triangle(8, 2, 3); 
        System.out.print("This is ");

        System.out.println(
                t4.verify() + " with sides as " + t4.getSideA() + " " + t4.getSideB() + " " + t4.getSideC() + " ");

    }

}

