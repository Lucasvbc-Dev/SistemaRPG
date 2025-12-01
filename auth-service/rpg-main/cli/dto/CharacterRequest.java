package com.lucasdev.cli.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CharacterRequest {
    private String name;
    private String type; // Ex: "Warrior", "Mage", "Archer"
}
