package com.rpg.combat.service;

import com.rpg.combat.command.AttackCommand;
import com.rpg.combat.command.CombatCommand;
import com.rpg.combat.model.CombatEntity;
import com.rpg.combat.model.CombatMatch;
import com.rpg.combat.observer.CombatObserver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@Service
public class CombatService {

    @Autowired
    private DamageCalculator damageCalculator;

    // Simula um repositório de partidas ativas
    private final Map<Long, CombatMatch> activeMatches = new HashMap<>();
    private Long matchIdCounter = 1L;

    public CombatMatch startMatch(CombatEntity player, CombatEntity enemy) {
        CombatMatch match = new CombatMatch(matchIdCounter++, Arrays.asList(player, enemy));
        activeMatches.put(match.getId(), match);

        // Exemplo de Observer: um logger de combate
        match.attach(new CombatObserver() {
            @Override
            public void update(String event, CombatEntity entity) {
                System.out.println("Observer Log: " + event + " - " + entity.getName());
            }
        });

        match.addLogEntry("Partida " + match.getId() + " iniciada entre " + player.getName() + " e " + enemy.getName());
        return match;
    }

    public CombatMatch executeTurn(Long matchId, String action, Long attackerId, Long targetId) {
        CombatMatch match = activeMatches.get(matchId); // ← CORRIGIDO
        if (match == null) {
            throw new IllegalArgumentException("Combate não encontrado");
        }

        CombatEntity attacker = match.getParticipants().stream()
                .filter(e -> e.getId().equals(attackerId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Atacante não encontrado"));

        CombatEntity target = match.getParticipants().stream()
                .filter(e -> e.getId().equals(targetId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Alvo não encontrado"));

        if (action.equals("attack")) {
            int baseDamage = Math.max(1, attacker.getAttack() - target.getDefense());

            // Se o alvo está defendendo, reduz o dano pela metade
            int finalDamage = baseDamage;
            if (target.isDefending()) {
                finalDamage = baseDamage / 2;
                target.setDefending(false); // Remove o estado de defesa após ser atacado
            }

            target.takeDamage(finalDamage);

            String logEntry = String.format("%s atacou %s causando %d de dano! (%s: %d HP restantes)",
                    attacker.getName(), target.getName(), finalDamage, target.getName(), target.getHealth());
            match.addLogEntry(logEntry);
            match.notifyObservers("attack", attacker);

            if (!target.isAlive()) {
                String defeatLog = String.format("%s foi derrotado! Fim do combate.", target.getName());
                match.addLogEntry(defeatLog);
                match.notifyObservers("defeat", target);
            }
        }

        return match;
    }

    public CombatMatch getMatch(Long matchId) {
        return activeMatches.get(matchId);
    }

    public CombatMatch executeDefend(Long matchId, Long entityId) {
        CombatMatch match = activeMatches.get(matchId); // ← CORRIGIDO
        if (match == null) {
            throw new IllegalArgumentException("Combate não encontrado");
        }

        CombatEntity defender = match.getParticipants().stream()
                .filter(e -> e.getId().equals(entityId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Entidade não encontrada"));

        // Marcar que a entidade está defendendo
        defender.setDefending(true);

        String logEntry = String.format("%s assumiu postura defensiva! Dano será reduzido em 50%% no próximo ataque.",
                defender.getName());
        match.addLogEntry(logEntry);
        match.notifyObservers("defend", defender);

        return match;
    }

    public CombatMatch executeHeal(Long matchId, Long entityId, int healAmount) {
        CombatMatch match = activeMatches.get(matchId); // ← CORRIGIDO
        if (match == null) {
            throw new IllegalArgumentException("Combate não encontrado");
        }

        CombatEntity healer = match.getParticipants().stream()
                .filter(e -> e.getId().equals(entityId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Entidade não encontrada"));

        int oldHealth = healer.getHealth();
        int newHealth = Math.min(healer.getHealth() + healAmount, healer.getMaxHealth());
        int actualHeal = newHealth - oldHealth;

        healer.setHealth(newHealth);

        String logEntry = String.format("%s usou uma poção e recuperou %d HP! (%d → %d HP)",
                healer.getName(), actualHeal, oldHealth, newHealth);
        match.addLogEntry(logEntry);
        match.notifyObservers("heal", healer);

        return match;
    }
}