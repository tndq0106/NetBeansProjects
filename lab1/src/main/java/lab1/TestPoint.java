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
class TestPoint

{

public static void main (String[] args)

{

Point A = new Point(5,6);

Point B = new Point(8,9);

System.out.printf("Distance between point A and point B : %.2f",A.distance(B));

}

}