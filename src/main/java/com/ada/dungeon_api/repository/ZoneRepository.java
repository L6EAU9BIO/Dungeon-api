package com.ada.dungeon_api.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ada.dungeon_api.model.Monster;
import com.ada.dungeon_api.model.Zone;

@Repository 
public interface ZoneRepository  extends JpaRepository<Zone, Integer>{
    List<Zone> findByNameContainingIgnoreCase(String name);

     Optional<Zone> findFirstByName(String name);
}
