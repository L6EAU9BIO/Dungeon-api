package com.ada.dungeon_api.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class MonsterControllerTest {
    @Autowired 
    private MockMvc mockMvc;

    @Test
    void typeFilterReturnsUndeadMonsters() throws Exception{
        mockMvc.perform(get("/monsters?type=undead"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].name").value("Squelette"));
    }

    @Test
    void unknownTypeReturns404() throws Exception{
        mockMvc.perform(get("/monsters?type=fairy"))
            .andExpect(status().isNotFound());
    }
}
