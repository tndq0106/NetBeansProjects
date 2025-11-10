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

public class Main {
    public static void drawParticle(int h,int w,int x,int y)
    {
        for (int i=0;i<h;i++) {
            System.out.println();
            for (int j=1;j<w-1;j++) {
                if (i==y && j==x) System.out.print("*");
                else System.out.print(" ");
            }

        }
    }


    public static void drawBox(int h, int w) {
        for (int i = 0; i < w+2; i++) {
            System.out.print("-");
        }
        System.out.println();
        for (int i = 0; i < h; i++){
            System.out.print("|");
            for (int j = 1; j < w+1; j++){
                System.out.print(" ");
            }
            System.out.print("|");
            System.out.println();
        }
        for (int i = 0; i < w+2; i++) {
            System.out.print("-");
        }
        System.out.println();
    }


    public static void main(String[] args) {
        Particle particle1 = new Particle(1,2);
        Particle particle2 = new Particle(4,6);
        Particle particle3 = new Particle(5,8);
        Box box = new Box(10,10);
        drawBox(10,10);
        drawParticle(10,10,3,4);


    }
}
