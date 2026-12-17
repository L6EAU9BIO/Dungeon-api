package com.ada.dungeon_api.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ada.dungeon_api.model.Monster;

@Repository 
public interface MonsterRepository extends JpaRepository<Monster , Integer>{

    List<Monster> findByTypeIgnoreCase(String type);

    Optional<Monster> findFirstByName(String name);
} 
