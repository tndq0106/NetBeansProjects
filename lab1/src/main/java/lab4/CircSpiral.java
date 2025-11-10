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

public class CircSpiral extends JPanel {
   public void paintComponent(Graphics g) {
	   super.paintComponent(g);
	   int centerX = getWidth() / 2;
       int centerY = getHeight() / 2;

       int RoundNumber = 7;

       int Start = 20;
       int Count = 50;

       for (int i = 0; i < RoundNumber; i++) {
           g.drawArc(centerX - Start, centerY - Start, 2 * Start, 2 * Start, 0,180);
//          
           g.drawArc(centerX - Start, centerY - Start, 2 * Start - Count , 2 * Start, 180, 180);
           Start +=Count;
      }
   }
}