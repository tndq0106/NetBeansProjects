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
import javax.swing.JFrame;

  public class DrawPanelTest
  {
 public static void main( String args[] )
  {
 DrawPanel panel = new DrawPanel();

JFrame app = new JFrame();
app.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE ); 
app.add( panel ); 
app.setSize( 250, 250 );
app.setVisible( true );
}}

