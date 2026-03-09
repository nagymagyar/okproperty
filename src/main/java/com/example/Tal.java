/*
* File: Tal.java
* Author: Zsitnyák Ádám
* Copyright: 2026, Sallai András
* Group: szit.hu
* Date: 2026-03-09
* Github: https://github.com/oktatrefakt/
* Licenc: MIT
*/

package com.example;


public class Tal {
    
    private String city;
    private String address;
    private int zipCode;
    
    public Tal() {
    }
    
    public Tal(String city, String address, int zipCode) {
        this.city = city;
        this.address = address;
        this.zipCode = zipCode;
    }
   
    public String getCity() {
        return city;
    }
    
    public String getAddress() {
        return address;
    }
    
    public int getZipCode() {
        return zipCode;
    }
 
    public void setCity(String city) {
        this.city = city;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public void setZipCode(int zipCode) {
        this.zipCode = zipCode;
    }
    
    @Override
    public String toString() {
        return city + " " + address + " " + zipCode;
    }
    
    public String toFileFormat() {
        return city + ":" + address + ":" + zipCode;
    }
}

