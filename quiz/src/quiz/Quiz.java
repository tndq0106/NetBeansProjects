/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package quiz;

/**
 *
 * @author mac
 */
import java.util.*;  

public class Quiz {
    public static int[] insertDescending(int[] arr, int x) {
        int[] newArr = new int[arr.length + 1];
        boolean inserted = false;

        for (int i = 0, j = 0; i < arr.length; i++, j++) {
            if (!inserted && x > arr[i]) {
                newArr[j] = x;
                inserted = true;
                i--;
            } else {
                newArr[j] = arr[i];
            }
        }

        if (!inserted) {
            newArr[newArr.length - 1] = x;
        }

        return newArr;
    }

    public static void main(String[] args) {
        int[] arr = { 13, 10, 5,  4, 2, 1 };

        Scanner sc= new Scanner(System.in);    //System.in is a standard input stream  
        System.out.print("Enter first number- ");  
        int a = sc.nextInt();  

        int[] newArr = insertDescending(arr, a);
        for (int item : newArr) {
            System.out.println(item);
        }
    }
}
