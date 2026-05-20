/*
* File: Termes.java
* Author: Csorba Péter
* Copyright: 2026, Csorba Péter
* Group: Szoft I/N
* Date: 2026-05-20
* Github: https://github.com/Gunkhu
* Licenc: MIT
*/
package com.example;

import java.time.LocalDate;

public class Termes {
    private int id;
    private String name;
    private String vineyard;
    private int harvest;
    private LocalDate harvestEnd;

    public Termes() {
    }

    public Termes(String name, String vineyard, int harvest, LocalDate harvestEnd) {
        this.name = name;
        this.vineyard = vineyard;
        this.harvest = harvest;
        this.harvestEnd = harvestEnd;
    }

    public Termes(int id, String name, String vineyard, int harvest, LocalDate harvestEnd) {
        this.id = id;
        this.name = name;
        this.vineyard = vineyard;
        this.harvest = harvest;
        this.harvestEnd = harvestEnd;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVineyard() {
        return vineyard;
    }

    public void setVineyard(String vineyard) {
        this.vineyard = vineyard;
    }

    public int getHarvest() {
        return harvest;
    }

    public void setHarvest(int harvest) {
        this.harvest = harvest;
    }

    public LocalDate getHarvestEnd() {
        return harvestEnd;
    }

    public void setHarvestEnd(LocalDate harvestEnd) {
        this.harvestEnd = harvestEnd;
    }

    
}
