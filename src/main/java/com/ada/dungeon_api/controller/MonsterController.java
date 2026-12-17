package com.ada.dungeon_api.controller;

import org.springframework.web.bind.annotation.RestController;

import com.ada.dungeon_api.model.Monster;
import com.ada.dungeon_api.service.MonsterService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController 
public class MonsterController {

    private final MonsterService service;

    public MonsterController(MonsterService service){
        this.service = service;
        
    }

    @GetMapping("/monsters")
    public ResponseEntity<Object> findAll(@RequestParam (required = false) String type) {
        List<Monster> monsters;
        if (type != null){
            monsters = service.findByType(type);
        } else {
            monsters = service.findAll();
        } if(monsters.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Aucun monstre ne correspond a votre recherche"));
        }
        return ResponseEntity.ok(monsters); 
    } 

    @PostMapping("/monsters")
    public ResponseEntity <Object> create(@RequestBody Monster monster){
        Optional<Monster> saved = service.create(monster);
        if (saved.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "La zone " + monster.getZoneId() + " n'existe pas"));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(saved.get());
    }
    

}
