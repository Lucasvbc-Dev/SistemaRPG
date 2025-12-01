package com.rpg.character.service;

import com.rpg.character.model.Character;
import com.rpg.character.repository.CharacterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CharacterService {

    @Autowired
    private CharacterRepository characterRepository;

    public Character createCharacter(Character character) {
        // Aplicação do princípio GRASP Creator: O CharacterService cria o objeto Character
        return characterRepository.save(character);
    }

    public Optional<Character> getCharacterById(Long id) {
        return characterRepository.findById(id);
    }

    public List<Character> getCharactersByUserId(Long userId) {
        return characterRepository.findByUserId(userId);
    }

    public Character updateCharacter(Long id, Character characterDetails) {
        Character character = characterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Character not found for this id :: " + id));

        character.setName(characterDetails.getName());
        character.setCharacterClass(characterDetails.getCharacterClass());
        character.setHealth(characterDetails.getHealth());
        character.setAttack(characterDetails.getAttack());
        character.setDefense(characterDetails.getDefense());
        character.setLevel(characterDetails.getLevel());

        return characterRepository.save(character);
    }
}
