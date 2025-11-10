/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lab3.Shapes;

/**
 *
 * @author mac
 */

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int chooseID = 0;
        int count = 0;
        do{
            System.out.println("Draw 5 shapes, choose number:");
            System.out.println("1.Line");
            System.out.println("2.Oval");
            System.out.println("3.Rectangle");
            chooseID = sc.nextInt();
            switch (chooseID){
                case 1:
                    drawLine();
                    break;
                case 2:
                    drawOval();
                    break;
                case 3:
                    drawRectangle();
                    break;
            }
            count +=1;
        }while (count < 5);
    }
    public static void drawLine(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Input the length: ");
        int length = sc.nextInt();
        MyLine line = new MyLine(length);
        line.draw();
    }
    public static void drawOval(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Input the height: ");
        int height = sc.nextInt();
        System.out.println("Input the width: ");
        int width = sc.nextInt();
        MyOval oval = new MyOval(height, width);
        oval.draw();
    }
    public static void drawRectangle(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Input the height: ");
        int height = sc.nextInt();
        System.out.println("Input the width: ");
        int width = sc.nextInt();
        MyRectangle rectangle = new MyRectangle(height, width);
        rectangle.draw();
    }
}
