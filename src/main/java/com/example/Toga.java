/*
* File: Toga.java
* Author: Zsitnyák Ádám
* Copyright: 2026, Sallai András
* Group: szit.hu
* Date: 2026-03-09
* Github: https://github.com/oktatrefakt/
* Licenc: MIT
*/

package com.example;

import java.util.Scanner;

public class Toga {
    
    private final Scanner scanner;
    
    public Toga() {
        this.scanner = new Scanner(System.in);
    }
    
   
    public void sim() {
        try {
            String city = readCity();
            String address = readAddress();
            int zipCode = readZipCode();
            
            Tal property = new Tal(city, address, zipCode);
            
            System.out.println(property.toString());
            Fem.le(property.toFileFormat());
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
    
    private String readCity() {
        System.out.print("Ingatlan települése: ");
        return scanner.nextLine();
    }
    
    private String readAddress() {
        System.out.print("Ingatlan címe: ");
        return scanner.nextLine();
    }
    
    private int readZipCode() {
        System.out.print("Ingatlan irányítószáma: ");
        String input = scanner.nextLine();
        return Integer.parseInt(input);
    }
}

