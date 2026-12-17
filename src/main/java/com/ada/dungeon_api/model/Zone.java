package com.ada.dungeon_api.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Zone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer id;
    private  String name;
    private  String description;
    private  int depth;

    public Zone(String name, String description, int depth){
        this.name = name;
        this.description = description;
        this.depth = depth;
    }

    protected Zone(){

    }

    public String getName() {return name;}
    public String getDescription() {return description;}
    public int getDepth() {return depth;}
    public Integer getId() {return id;}

    public void setName(String name) {this.name = name;}
    public void setDescription(String description) {this.description = description;}
    public void setDepth(int depth) {this.depth = depth;}

}
 