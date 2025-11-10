/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lab3.Point2D3D;

/**
 *
 * @author mac
 */
public class Main {
    public static void main(String[] args) {
        Point2D point2D = new Point2D(3f,4f);
        Point3D point3D = new Point3D(3f,5f,7f);
        System.out.println(point2D.toString());
        System.out.println(point3D.toString());
    }
}