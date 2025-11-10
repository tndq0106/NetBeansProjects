/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lab6;

/**
 *
 * @author mac
 */
import java.util.*;

public class Main {
    public static void main(String[] args){
        //Question1
        //QuestionB
        MyPair<String, Integer> m1 = new MyPair<>("DiemQuyen", 19);
        //QuestionC
        MyPair<String, Double> m2 = new MyPair<>("DiemQuyen", 19.1);
        //QuestionD:
        //cannot assign m1 = m2;
        //QuestionE,F
        MyPair<String, Integer>[] grades = new MyPair[5];
        grades[0] = new MyPair<>("DiemQuyen1", 1);
        grades[1] = new MyPair<>("DiemQuyen2", 2);
        grades[2] = new MyPair<>("DiemQuyen3", 3);
        grades[3] = new MyPair<>("DiemQuyen4", 4);
        grades[4] = new MyPair<>("DiemQuyen5", 5);

        for(MyPair i: grades){
            System.out.println(i);
        }
        //QuestionG
        MyPair<MyPair<Integer, Integer>, String> appointment = new MyPair<>(new MyPair<>(20,07), "DiemQuyen");

        System.out.println(appointment.Fst.Snd);
        //QuestionH
        MyPair m3 = m1.MySwap();
        System.out.println(m3);
        //Question2
        //Question2.1.a
        MyMap map = new MyMap();
        map.put("1", 1);
        map.put("2", 2);
        map.put("Hello", 123);
        map.put(123, "Hello");
        map.Printall();
        
        MyMap<String, Integer> mapp = new MyMap();
        mapp.put("12", 12);
        mapp.put("13", 13);
        mapp.put("DQT", 14);
        mapp.Printall();
    }
}