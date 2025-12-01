package com.rpg.combat.controller;

import com.rpg.combat.model.CombatEntity;
import com.rpg.combat.model.CombatMatch;
import com.rpg.combat.service.CombatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/combat")
@CrossOrigin(origins = "*") // Adicione CORS se necessário
public class CombatController {

    @Autowired
    private CombatService combatService;

    @PostMapping("/start")
    public ResponseEntity<CombatMatch> startCombat(@RequestBody CombatEntity[] entities) {
        if (entities.length != 2) {
            return ResponseEntity.badRequest().build();
        }

        // Criar novas instâncias garantindo que maxHealth seja setado
        CombatEntity player = new CombatEntity(
                entities[0].getId(),
                entities[0].getName(),
                entities[0].getHealth(),
                entities[0].getAttack(),
                entities[0].getDefense()
        );

        CombatEntity enemy = new CombatEntity(
                entities[1].getId(),
                entities[1].getName(),
                entities[1].getHealth(),
                entities[1].getAttack(),
                entities[1].getDefense()
        );

        CombatMatch match = combatService.startMatch(player, enemy);
        return ResponseEntity.ok(match);
    }

    @PostMapping("/{matchId}/turn")
    public ResponseEntity<CombatMatch> executeTurn(
            @PathVariable Long matchId,
            @RequestParam String action,
            @RequestParam Long attackerId,
            @RequestParam Long targetId) {
        try {
            CombatMatch match = combatService.executeTurn(matchId, action, attackerId, targetId);
            return ResponseEntity.ok(match);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @GetMapping("/{matchId}")
    public ResponseEntity<CombatMatch> getMatchStatus(@PathVariable Long matchId) {
        CombatMatch match = combatService.getMatch(matchId);
        if (match == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(match);
    }

    @PostMapping("/{matchId}/defend")
    public ResponseEntity<CombatMatch> defend(
            @PathVariable Long matchId,
            @RequestParam Long entityId) {

        try {
            CombatMatch match = combatService.executeDefend(matchId, entityId);
            return ResponseEntity.ok(match);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/{matchId}/heal")
    public ResponseEntity<CombatMatch> heal(
            @PathVariable Long matchId,
            @RequestParam Long entityId,
            @RequestParam int amount) {

        try {
            CombatMatch match = combatService.executeHeal(matchId, entityId, amount);
            return ResponseEntity.ok(match);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}