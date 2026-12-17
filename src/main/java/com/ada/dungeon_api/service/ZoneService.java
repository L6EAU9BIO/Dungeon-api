package com.ada.dungeon_api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ada.dungeon_api.model.Monster;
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
        return zoneRepository.findByNameContainingIgnoreCase(name);
    }

    public Zone create(Zone zone){
        return zoneRepository.save(zone);
    }

    public Optional<Zone> update(String name, Zone newVersion){
        Optional<Zone> found = zoneRepository.findFirstByName(name);
        if(found.isEmpty()){
            return Optional.empty();
        }
        Zone zone = found.get();

        zone.setName(newVersion.getName());
        zone.setDescription(newVersion.getDescription());
        zone.setDepth(newVersion.getDepth());

        return Optional.of(zoneRepository.save(zone));
    }
}
