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
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

public class LineSquare extends JPanel{
	  public void paintComponent(Graphics g){
	    super.paintComponent(g);
	    int n = 20;
	    int width = getWidth();
	    int height = getHeight();
	    int StepWidth = width/ n;
	    int StepHeight = height/ n;
	    g.setColor(Color.pink);
	    
//	  for (int i = 1; i <= 10; i++) {
	    g.drawLine(getWidth()-20,getHeight()-20,getWidth()-20,20);
	    g.drawLine(getWidth()-20,20,20,20);
	    g.drawLine(20,20,20,getHeight()-40);
	    g.drawLine(20,getHeight()-40,getWidth()-40,getHeight()-40);
	    g.drawLine(getWidth()-40,getHeight()-40,getWidth()-40,40);
	    g.drawLine(getWidth()-40,40,40,40);
	    g.drawLine(40,40, 40,getHeight()-60);
	    g.drawLine(40,getHeight()-60, getWidth()-60,getHeight()-60);
	    g.drawLine(getWidth()-60,getHeight()-60, getWidth()-60,60);
	    g.drawLine(getWidth()-60,60,60,60);
	    g.drawLine(60,60, 60,getHeight()-80);
	    g.drawLine(60,getHeight()-80, getWidth()-80,getHeight()-80);
	    g.drawLine(getWidth()-80,getHeight()-80, getWidth()-80,80);
	    g.drawLine(getWidth()-80,80,80,80);
	    g.drawLine(80,80, 80,getHeight()-100);
	    g.drawLine(80,getHeight()-100, getWidth()-100,getHeight()-100);
	    g.drawLine(getWidth()-100,getHeight()-100, getWidth()-100,100);
	    g.drawLine(getWidth()-100,100,100,100);
	    g.drawLine(100,100, 100,getHeight()-120);
	    g.drawLine(100,getHeight()-120, getWidth()-120,getHeight()-120);
	    g.drawLine(getWidth()-120,getHeight()-120, getWidth()-120,120);
	   
	    }
	 
	
}
