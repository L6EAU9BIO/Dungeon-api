package com.ada.dungeon_api.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Monster {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer id;
    private  String name;
    private  String type;
    private  int level;
    private  Integer zoneId;
    private  List <String> loots;

    public  Monster(String name, String type, int level, Integer zoneId, List <String> loots){
        this.name = name;
        this.type = type;
        this.level = level;
        this.zoneId = zoneId;
        this.loots = loots;
    }

    protected Monster() {}
    
    public String getName() {return name;}
    public String getType() {return type;}
    public int getLevel() {return level;}
    public Integer getZoneId() {return zoneId;}
    public List <String> getLoots() {return loots;}
    public Integer getId(){ return id;}

    public void setName(String name) {this.name = name;}
    public void setType(String type) {this.type = type;}
    public void setLevel(int level) {this.level = level;}
    public void setZoneId(Integer zoneId) {this.zoneId = zoneId;}
    public void setLoots(List<String> loots) {this.loots = loots;}



}
