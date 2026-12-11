package com.ada.dungeon_api.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.ada.dungeon_api.model.Zone;

@Repository 
public class ZoneRepository {
    private final List<Zone> zones = new ArrayList<>();

    public ZoneRepository()
    {
        zones.add(new Zone("Caves", "Galeries humides a l'entree du donjon", 1));
        zones.add(new Zone("Crypte", "Tombeaux oublies", 2));
        zones.add(new Zone("Volcan", "Coeur brulant du donjon", 3));
    }

    public List<Zone> findAll() {return zones;}
}
