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
public class Triangle 
{

    int a, b, c; // declaring variables

    public Triangle(int x, int y, int z) // constructor

    {

        a = x;

        b = y;

        c = z;

    }

    public int getSideA() // get method for side a

    {

        return a;

    }

    public int getSideB() // get method for side b

    {

        return b;

    }

    public int getSideC() // get method for side c

    {

        return c;

    }

    public String verify() // verify method for returning type of triangle

    {

        if (a == b && b == c)

        {

            return "Equilateral Triangle";

        }

        else if ((a == b && b != c) || (a != b && c == a) || (c == b && c != a))

        {

            return "Isosceles Triangle";

        }

        else if (a >= (b + c) || c >= (b + a) || b >= (a + c))

        {

            return "Not Triangle";

        }

        else if (a != b && b != c && c != a)

        {

            return "Scalene Triangle";

        }

        else

        {

            return "Not Triangle";

        }

    }

}
