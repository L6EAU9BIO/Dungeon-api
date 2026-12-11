package com.ada.dungeon_api.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ada.dungeon_api.model.Zone;
import com.ada.dungeon_api.repository.ZoneRepository;

@Service 
public class ZoneService {
    private final ZoneRepository zoneRepository;

    public ZoneService(ZoneRepository zoneRepository){
        this.zoneRepository = zoneRepository;
    }

    public List<Zone> findAll() {
        return zoneRepository.findAll();
    }

    public List<Zone> findByName(String name){
        List<Zone> result = new ArrayList<>();
        for (Zone zone : zoneRepository.findAll()) {
            if(zone.getName().toLowerCase().contains(name.toLowerCase())){
                result.add(zone);
            }
        }
        return result;
    }
}
