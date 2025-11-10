/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lab4;

/**
 *
 * @author mac
 */


import java.awt.Graphics;
import java.awt.Color;
import javax.swing.JPanel;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.util.Random;

public class Barchart extends JPanel {

    public ArrayList<Integer> a = new ArrayList<Integer>();


    public void setBar() {
        int b;
        for (int i = 0; i < 5; i++) {
            b = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter the length of bar" + (i + 1)));
            a.add(b);
            System.out.println(a.get(i));
        }
    }

    public void display(Graphics g, int x, int y, int width, int height) {
        Random rand = new Random();
        float a = rand.nextFloat();
        float b = rand.nextFloat();
        float c = rand.nextFloat();
        g.setColor(new Color(a, b, c));
        g.fillRect(x, y, width, height);

    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        int n = 15;
        int Width = getWidth();
        int Height = getHeight();
        int stepWidth = Width / n;
        int stepHeight = Height / n;
        for (int i = 0; i < 5; i++) {
            display(g, 0, 2*stepHeight + (i * stepHeight + stepHeight * i), a.get(i) * 30, stepHeight);
        }

    }

}

