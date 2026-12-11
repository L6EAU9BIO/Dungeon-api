package com.ada.dungeon_api.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ada.dungeon_api.model.Monster;
import com.ada.dungeon_api.repository.MonsterRepository;

@Service 
public class MonsterService {
    private final MonsterRepository monsterRepository;
    
    public MonsterService(MonsterRepository monsterRepository){
        this.monsterRepository = monsterRepository;
    }

    public List <Monster> findAll() {
        return monsterRepository.findAll();
    }

    public List <Monster> findByType(String type) {
        List<Monster> result = new ArrayList<>();
        for(Monster monster : monsterRepository.findAll()) {
            if(monster.getType().equalsIgnoreCase(type)){
                result.add(monster);
            }
        }
        return result;
    }

    public void create(Monster monster){
        monsterRepository.create(monster);
    }

    
}
