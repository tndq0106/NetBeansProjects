/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author mac
 */
public class Testconnector {
    public static void main(String[] args){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Success to connect ");
        }
        catch(Exception e){
            System.out.println("Fail to connect "+e.getMessage());
            
        }
    }
    
}
