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
import java.util.Map;
import java.util.HashMap;

public class MyMap<K extends Object, V extends Object>{
    private Map<K, V> map = new HashMap<>();

    public V get(K key){
        return map.get(key);
    }
    public void put (K key, V value){
        map.put(key, value);
    }
    public void Printall(){
        for (K key :map.keySet()){
            System.out.printf("Key: %s\t -> Value: %s\n", key, map.get(key));
        }
        System.out.println("\n");
    }
}
