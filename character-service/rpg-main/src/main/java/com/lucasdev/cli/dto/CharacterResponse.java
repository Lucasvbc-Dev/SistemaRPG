package com.lucasdev.cli.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CharacterResponse {
    private Long id;
    private String name;
    private String type;
    private int level;
    private int health;
    private int attack;
    private int defense;
    private String ownerUsername;
}
