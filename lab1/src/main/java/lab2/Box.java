/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lab2;

/**
 *
 * @author mac
 */
public class Box {

    private int heigh;
    private int width;

    public void setHeigh(int inHeigh) {
        this.heigh = inHeigh;
    }
    public void setWidth(int inWidth) {
        this.width = inWidth;
    }

    public int getHeigh() {
        return heigh;
    }
    public int getWidth() {
        return width;
    }
    public Box (int inHeigh, int inWidth){
        this.heigh = inHeigh;
        this.width = inWidth;
    }


}
