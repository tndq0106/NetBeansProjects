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
	public class LineArt extends JPanel{
	  public void paintComponent(Graphics g){
	    super.paintComponent(g);
	    int n = 50;
	    int width = getWidth();
	    int height = getHeight();

	    int StepWidth = width/ n;
	    int StepHeight = height/ n;
	    
	    int count = 0;
	    while(count <= n){
	      g.drawLine(0,0 + count*StepWidth, 0+(count + 1)*StepHeight ,getHeight() );
	      count++;
//	      g.drawLine(getWidth(),0 +StepHeight*count , getWidth() - (count+1)*StepWidth, getHeight());
//	      count++;
//	      g.drawLine(0,getHeight()-(count)*StepHeight , 0+(count+1)*StepWidth,0);
//	      count++;
//	      g.drawLine(getWidth(),getHeight()-(count)*StepHeight , getWidth()-(count+1)*StepWidth,0);
//	      count++;
	  }
	  }
	}
