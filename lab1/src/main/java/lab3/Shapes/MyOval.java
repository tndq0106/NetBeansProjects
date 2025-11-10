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
public class MyOval extends MyBoundedShape {

    private int height;
    private int width;

    public MyOval(int height, int width){
        this.height = height;
        this.width = width;
    }

    public double getArea(){
        return height*width*3.14;
    }

    @Override
    public void draw() {

        System.out.println("***** This is an Oval *****");
        
    }
}

