package com.ada.dungeon_api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ada.dungeon_api.model.Monster;
import com.ada.dungeon_api.repository.MonsterRepository;
import com.ada.dungeon_api.repository.ZoneRepository;

@Service 
public class MonsterService {
    private final ZoneRepository zoneRepository;
    private final MonsterRepository monsterRepository;
    
    public MonsterService(MonsterRepository monsterRepository, ZoneRepository zoneRepository ){
        this.monsterRepository = monsterRepository;
        this.zoneRepository = zoneRepository;
    }

    public List <Monster> findAll() {
        return monsterRepository.findAll();
    }

    public List <Monster> findByType(String type) {
        return monsterRepository.findByTypeIgnoreCase(type);
    }

    public Optional<Monster> create(Monster monster){
    Integer zoneId = monster.getZoneId();
    if (zoneId != null && !zoneRepository.existsById(zoneId)) {
        return Optional.empty();
    }
    return Optional.of(monsterRepository.save(monster));
    }

    public Optional<Monster> update(String name, Monster newVersion){
        Optional<Monster> found = monsterRepository.findFirstByName(name);
        if(found.isEmpty()){
            return Optional.empty();
        }
        Monster monster = found.get();

        monster.setName(newVersion.getName());
        monster.setType(newVersion.getType());
        monster.setLevel(newVersion.getLevel());
        monster.setLoots(newVersion.getLoots());
        monster.setZoneId(newVersion.getZoneId());

        return Optional.of(monsterRepository.save(monster));
    }
}

    

