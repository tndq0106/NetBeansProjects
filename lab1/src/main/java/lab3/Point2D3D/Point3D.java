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
public class Point3D extends Point2D {
    private float z = 0.0f;
    public Point3D(float x, float y, float z) {
        super(x, y);
        this.z = z;
    }

    public float getZ() {
        return z;
    }

    public void setZ(float z) {
        this.z = z;
    }

    public float[] getXYZ(){
        float[] b = new float[3];
        b[0] = getX();
        b[1] = getY();
        b[2] = z;
        return b;
    }

    public void setXYZ(float x, float y, float z){
        setX(x);
        setY(y);
        this.z = z;
    }

    @Override
    public String toString() {
        return String.format("(%.1f;%.1f;%.1f)",getX(), getY(), getZ());

    }
}

