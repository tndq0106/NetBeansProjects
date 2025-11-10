/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lab3.TriangleandPoint;

/**
 *
 * @author mac
 */
public class MyTriangle {

    private MyPoint v1, v2, v3;
    double edge1, edge2, edge3;
    public MyTriangle(MyPoint v1, MyPoint v2, MyPoint v3){
        this.v1 = v1;
        this.v2 = v2;
        this.v3 = v3;

    }
    public MyTriangle(int x1, int y1, int x2, int y2, int x3, int y3) {
        this.v1 = new MyPoint(x1,y1);
        this.v2 = new MyPoint(x2,y2);
        this.v3 = new MyPoint(x3,y3);
    }
    public double distance(MyPoint v1, MyPoint v2){
        double distance = Math.sqrt((v1.getX() - v2.getX())*(v1.getX()-v2.getX()) + (v1.getY() - v2.getY())*(v1.getY() - v2.getY()));
        return distance;
    }
    public String toString(){
        return "My Triangle[v1=(" + v1.getX() + "," + v1.getY() + "),v2=(" + v2.getX() + "," + v2.getY() + "),v3=(" + v3.getX() + "," + v3.getY() + ")]";
    }
    public double getPerimeter(){
        edge1 = distance(v1, v2);
        edge2 = distance(v2, v3);
        edge3 = distance(v3, v1);
        return edge1 + edge2 + edge3;
    }
    public String getType(){
        String answer="";
        if ((edge1 + edge2) <= edge3 || (edge2 + edge3) <= edge1 || (edge1 + edge3) <= edge2 ) {
            answer = "Not a Triangle";
        }
        else {
            if (edge1 == edge2 && edge1 == edge3) {
                answer = "Equilateral";
            }
            if (edge1 == edge2|| edge1 == edge3 || edge2 == edge3) {
                answer = "Isosceles";
            }
            else {
                answer = "Scalene";
            }
        }
        return answer;
    }
}
