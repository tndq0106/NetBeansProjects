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
import java.util.Random;

public class Particle {
    private static int x;
    private static int y;
    public static int particleCount = 0;

    public void setX(int inX) {
        this.x = inX;
    }
    public int getX() {
        return x;
    }


    public void setY(int inY) {
        this.y = inY;
    }
    public int getY() {
        return y;
    }


    public Particle(int inX, int inY){
        this.x = inX;
        this.y = inY;
    }


    public void Move(){
        Random random = new Random();
        int move = 1 + random.nextInt(8); 
        switch (move){
            case 1: //North 
                y = y - 1;
                break;
            case 2: //North East
                y = y - 1;
                x = x + 1;
                break;
            case 3: //East
                x = x + 1;
                break;
            case 4: //South East
                y = y + 1;
                x = x + 1;
            case 5: //South
                y = y + 1;
                break;
            case 6: //South West
                y = y + 1;
                x = x - 1;
                break;
            case 7: //West
                x = x - 1;
                break;
            case 8: //North West
                y = y - 1;
                x = x - 1;
                break;
        }
    }
}

