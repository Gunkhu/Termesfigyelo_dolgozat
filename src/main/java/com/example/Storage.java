/*
* File: Storage.java
* Author: Csorba Péter
* Copyright: 2026, Csorba Péter
* Group: Szoft I/N
* Date: 2026-05-20
* Github: https://github.com/Gunkhu
* Licenc: MIT
*/
package com.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Storage {
   public static List<Termes> readContent(){
    try {
        return tryreadContent();
    } catch (FileNotFoundException e) {
        e.printStackTrace();
        return null;
    }    
   } 
   public static List<Termes> tryreadContent()throws FileNotFoundException{
    List<Termes> termesList = new ArrayList<>();
    File file = new File("termes.txt");
    try(Scanner sc = new Scanner(file)){
        sc.nextLine();
        while(sc.hasNextLine()){
            String line = sc.nextLine();
            String[] parts = line.split(":");
            Termes termes = new Termes();
            termes.setId(Integer.parseInt(parts[0]));
            termes.setName(parts[1]);
            termes.setVineyard(parts[2]);
            termes.setHarvest(Integer.parseInt(parts[3]));
            termes.setHarvestEnd(LocalDate.parse(parts[4]));
            termesList.add(termes);
        }
    }
    return termesList;
   } 
}
