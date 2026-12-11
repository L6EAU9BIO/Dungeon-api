package com.ada.dungeon_api.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.ada.dungeon_api.model.Monster;

@Repository 
public class MonsterRepository {
    private final List <Monster> monsters = new ArrayList<>();

    public MonsterRepository(){
        monsters.add(new Monster( "Gobelin", "humanoid", 3, "Caves", List.of("Dague", "Or")));
        monsters.add(new Monster( "Squelette", "undead", 5, "Crypte", List.of("Os", "Epee rouillee")));
        monsters.add(new Monster( "Slime", "beast", 1, "Caves", List.of("Gelee")));
        monsters.add(new Monster( "Liche", "undead", 12, "Crypte", List.of("Grimoire", "Or")));
        monsters.add(new Monster( "Dragon", "beast", 20, "Volcan", List.of("Ecaille", "Or", "Poche de feu")));
        monsters.add(new Monster( "Troll des cavernes", "giant", 9, "Caves", List.of("Masse d'os", "Or")));
    }

    public List<Monster> findAll() {return monsters; }

    public void create(Monster monster) {monsters.add(monster);}
}
