package com.ada.dungeon_api.model;

public class Zone {
    private final String name;
    private final String description;
    private final int depth;

    public Zone(String name, String description, int depth){
        this.name = name;
        this.description = description;
        this.depth = depth;
    }

    public String getName() {return name;}
    public String getDescription() {return description;}
    public int getDepth() {return depth;}

}
