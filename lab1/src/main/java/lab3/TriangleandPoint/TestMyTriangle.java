/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lab3.TriangleandPoint;

/**
 *
 * @author mac
 */
public class TestMyTriangle {
    public static void main(String[] args) {
        MyPoint p1 = new MyPoint(0,0);
        MyPoint p2 = new MyPoint(5,0);
        MyPoint p3 = new MyPoint(5,5);
        MyTriangle triangle1  = new MyTriangle(p1, p2, p3);
        System.out.println(triangle1.toString() + "\nPerimeter: "+ triangle1.getPerimeter() );
        System.out.println(triangle1.getType());
        MyTriangle triangle2 = new MyTriangle(0, 0, 5, 0, 5, 5);
        System.out.println(triangle2.toString() + "\nPerimeter: "+ triangle2.getPerimeter() );
        System.out.println(triangle2.getType());
    }

}
