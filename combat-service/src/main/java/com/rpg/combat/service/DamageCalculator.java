package com.rpg.combat.service;

import com.rpg.combat.strategy.DamageStrategy;
import org.springframework.stereotype.Service;

/**
 * Classe que utiliza o padrão Strategy para calcular o dano.
 * O Aspecto de Logging (POA) será aplicado ao método calculateDamage.
 */
@Service
public class DamageCalculator {

    private DamageStrategy strategy;

    public void setStrategy(DamageStrategy strategy) {
        this.strategy = strategy;
    }

    public int calculateDamage(int baseAttack, int targetDefense) {
        if (strategy == null) {
            throw new IllegalStateException("Damage Strategy must be set before calculation.");
        }
        return strategy.calculateDamage(baseAttack, targetDefense);
    }
}
