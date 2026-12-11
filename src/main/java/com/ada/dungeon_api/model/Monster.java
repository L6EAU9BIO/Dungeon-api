package com.ada.dungeon_api.model;

import java.util.List;

public class Monster {
    private final String name;
    private final String type;
    private final int level;
    private final String zone;
    private final List <String> loots;

    public Monster(String name, String type, int level, String zone, List <String> loots){
        this.name = name;
        this.type = type;
        this.level = level;
        this.zone = zone;
        this.loots = loots;
    }
    
    public String getName() {return name;}
    public String getType() {return type;}
    public int getLevel() {return level;}
    public String getZone() {return zone;}
    public List <String> getLoots() {return loots;}

}
