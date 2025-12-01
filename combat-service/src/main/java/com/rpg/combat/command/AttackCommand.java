package com.rpg.combat.command;

import com.rpg.combat.model.CombatEntity;
import com.rpg.combat.service.DamageCalculator;
import com.rpg.combat.strategy.PhysicalDamageStrategy;

public class AttackCommand implements CombatCommand {

    private final CombatEntity attacker;
    private final CombatEntity target;
    private final DamageCalculator damageCalculator;

    public AttackCommand(CombatEntity attacker, CombatEntity target, DamageCalculator damageCalculator) {
        this.attacker = attacker;
        this.target = target;
        this.damageCalculator = damageCalculator;
    }

    @Override
    public String execute() {
        damageCalculator.setStrategy(new PhysicalDamageStrategy());
        int damage = damageCalculator.calculateDamage(attacker.getAttack(), target.getDefense());
        target.takeDamage(damage);
        return String.format("%s atacou %s e causou %d de dano. %s agora tem %d de vida.",
                attacker.getName(), target.getName(), damage, target.getName(), target.getHealth());
    }
}
