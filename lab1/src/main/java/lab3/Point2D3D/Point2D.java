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
public class Point2D {
    private float x = 0.0f;
    private float y = 0.0f;

    public Point2D(float x, float y){
        setX(x);
        setY(y);
    }

    public float getX() {
        return x;
    }
    public void setX(float x) {
        this.x = x;
    }
    public float getY() {
        return y;
    }
    public void setY(float y) {
        this.y = y;
    }
    public void setXY(float x, float y){
        setX(x);
        setY(y);
    }
    public float[] getXY(){
        float[] array = new float[2];
        array[0] = x;
        array[1] = y;
        return array;
    }
    public String toString(){
        return String.format("(%.1f;%.1f)",getX(),getY());
    }
}

