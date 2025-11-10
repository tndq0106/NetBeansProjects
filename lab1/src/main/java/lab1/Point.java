/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lab1;

/**
 *
 * @author mac
 */
class Point

{

private int x,y;

public Point(int x,int y)

{

this.x = x;

this.y = y;

}

double distance(Point target) 

{

return Math.sqrt((this.x -target.x)*(this.x -target.x)+ (this.y -target.y)*(this.y -target.y));

}
}
