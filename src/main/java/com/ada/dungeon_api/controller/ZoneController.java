package com.ada.dungeon_api.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ada.dungeon_api.model.Zone;
import com.ada.dungeon_api.service.ZoneService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController 
public class ZoneController {
    private final ZoneService service;

    public ZoneController(ZoneService service) {
        this.service = service;
    }

    @GetMapping ("/zones")
    public ResponseEntity<Object> findAll(@RequestParam (required = false) String name) {
        List<Zone> zones;
        if (name!= null){
            zones = service.findByName(name);
        } else {
            zones = service.findAll();
        } 
        if (zones.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Aucune zonne ne correspond à votre recherche"));
        }
        return ResponseEntity.ok(zones);
    }

    @PostMapping("/zones")
    public ResponseEntity<Zone> create(@RequestBody Zone zone) {
        Zone saved = service.create(zone);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    
}
