package com.rpg.combat.strategy;

/**
 * Padrão Strategy: Define a interface para diferentes algoritmos de cálculo de dano.
 */
public interface DamageStrategy {
    int calculateDamage(int baseAttack, int targetDefense);
}
