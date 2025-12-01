package com.rpg.character.controller;

import com.rpg.character.model.Character;
import com.rpg.character.model.InventoryItem;
import com.rpg.character.service.CharacterService;
import com.rpg.character.service.InventoryProxyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/characters")
public class CharacterController {

    @Autowired
    private CharacterService characterService;

    @Autowired
    private InventoryProxyService inventoryProxyService;

    @PostMapping
    public ResponseEntity<Character> createCharacter(@RequestBody Character character) {
        return ResponseEntity.ok(characterService.createCharacter(character));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Character> getCharacterById(@PathVariable Long id) {
        return characterService.getCharacterById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Character>> getCharactersByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(characterService.getCharactersByUserId(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Character> updateCharacter(@PathVariable Long id, @RequestBody Character characterDetails) {
        return ResponseEntity.ok(characterService.updateCharacter(id, characterDetails));
    }

    // Rotas de Inventário usando o Proxy
    @GetMapping("/{characterId}/inventory")
    public ResponseEntity<List<InventoryItem>> getInventory(@PathVariable Long characterId, @RequestParam Long userId) {
        // userId é passado como parâmetro para simular a verificação de permissão do Proxy
        return ResponseEntity.ok(inventoryProxyService.getInventory(characterId, userId));
    }

    @PostMapping("/{characterId}/inventory")
    public ResponseEntity<InventoryItem> addItemToInventory(@PathVariable Long characterId, @RequestBody InventoryItem item) {
        item.setCharacterId(characterId);
        return ResponseEntity.ok(inventoryProxyService.saveItem(item));
    }
}
