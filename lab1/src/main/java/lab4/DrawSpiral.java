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

import javax.swing.JPanel;

import javax.swing.JFrame;

public class DrawSpiral extends JPanel {

public void paintComponent(Graphics g) {

//getting the cordinate for the start point

int x = getSize().width / 2 - 10;

int y = getSize().height/ 2 - 10;

int width = 15;

int height = 15;

int startAngle = 0;

int arcAngle = 180;

int depth = 10;

//drawing 15 circles.

for (int i = 0; i < 20; i++) {

if (i % 2 == 0) {

// g.drawArc(x + 10, y + 10, width, height, startAngle + 10, -arcAngle);

// x = x - 5;

//updating the y-cordinate

y = y - depth;

//increasing the width after previous arc

width = width + 2 * depth;

height = height + 2 * depth;

//drawing an arce

  

g.drawArc(x, y, width, height, startAngle, -arcAngle);

} else {

// g.drawArc(x + 10, y + 10, width, height, startAngle + 10, arcAngle);

x = x - 2 * depth;

y = y - depth;

width = width + 2 * depth;

height = height + 2 * depth;

g.drawArc(x, y, width, height, startAngle, arcAngle);

}
}
}
}


