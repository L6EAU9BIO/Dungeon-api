package com.ada.dungeon_api.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ada.dungeon_api.model.Monster;

@Repository 
public interface MonsterRepository extends JpaRepository<Monster , Integer>{

    
} 
