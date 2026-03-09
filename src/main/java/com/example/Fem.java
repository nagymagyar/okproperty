/*
* File: Fem.java
* Author: Zsitnyák Ádám
* Copyright: 2026, Sallai András
* Group: szit.hu
* Date: 2026-03-09
* Github: https://github.com/oktatrefakt/
* Licenc: MIT
*/

package com.example;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;


public class Fem {
    
    private static final String FILE_NAME = "adat.txt";
    
    /**
     * @param content the content to write to file
     */
    public static void le(String content) {
        if (content == null || content.isEmpty()) {
            System.err.println("Error: Content cannot be empty");
            return;
        }
        
        try (FileWriter writer = new FileWriter(FILE_NAME, StandardCharsets.UTF_8, true)) {
            writer.write(content);
            writer.write("\n");
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }
}

