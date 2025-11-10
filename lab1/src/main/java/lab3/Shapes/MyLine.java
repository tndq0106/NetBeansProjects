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
public class MyLine extends MyShape {
    private int length;

    public MyLine(int length){
        this.length = length;
    }
    @Override
    void draw() {
        for (int i = 0; i < length; i++) {
            System.out.print("*");
        }
        System.out.println("");
    }
}
