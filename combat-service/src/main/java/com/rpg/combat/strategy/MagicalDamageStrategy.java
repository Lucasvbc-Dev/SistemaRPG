package com.rpg.combat.strategy;

import org.springframework.stereotype.Component;

@Component
public class MagicalDamageStrategy implements DamageStrategy {
    @Override
    public int calculateDamage(int baseAttack, int targetDefense) {
        // Dano mágico: Ataque * 1.5 - Defesa * 0.2
        return (int) Math.max(0, (baseAttack * 1.5) - (targetDefense * 0.2));
    }
}
