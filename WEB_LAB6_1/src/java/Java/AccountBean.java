package Java;



/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author mac
 */
public class AccountBean {
    private String name;
    private String visa;
    private String address;
    
    public AccountBean(String name, String visa, String address){
        this.name = name;
        this.visa = visa;
        this.address = address;
        
    }

    AccountBean() {
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVisa() {
        return visa;
    }

    public void setVisa(String visa) {
        this.visa = visa;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
    
    @Override
    public String toString(){
        return "Name: " + this.name + " VISA: " + this.visa + " Address: " + this.address;
    }
    
}
