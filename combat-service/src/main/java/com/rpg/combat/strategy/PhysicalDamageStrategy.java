package com.rpg.combat.strategy;

import org.springframework.stereotype.Component;

@Component
public class PhysicalDamageStrategy implements DamageStrategy {
    @Override
    public int calculateDamage(int baseAttack, int targetDefense) {
        // Dano físico simples: Ataque - Defesa
        return Math.max(0, baseAttack - (targetDefense / 2));
    }
}
