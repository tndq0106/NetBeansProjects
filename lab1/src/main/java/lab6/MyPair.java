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
public class MyPair<T, U> {
    public final T Fst;
    public final U Snd;

    public MyPair(T fst, U snd){
        this.Fst = fst;
        this.Snd = snd;
    }

    public String toString(){
        return "(" + Fst + ", " + Snd + ")";
    }

    public MyPair<U, T> MySwap(){
        return new MyPair<>(Snd, Fst);
    }
}

