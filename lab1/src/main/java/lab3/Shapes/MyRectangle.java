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
public class MyRectangle extends MyBoundedShape{
    private int height, width;
    public MyRectangle(int height, int width){
        this.height = height;
        this.width = width;
    }

    public void draw(){
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();
    }
    @Override
    public double getArea() {
        return width*height;
    }

}
