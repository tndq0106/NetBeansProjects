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

public class DrawOneSetOfLines extends JPanel{
	public void paintComponent(Graphics g){
	    super.paintComponent(g);
	    int times = 15;
	    int width = getWidth();
	    int height = getHeight();

	    int Width = width/ times;
	    int Height = height/ times;

	    int count = 0;
	    while(count < times){
	      g.drawLine(0,0,count * Width, height - count * Height);
	      count++;

	    }
	  }

	
}
