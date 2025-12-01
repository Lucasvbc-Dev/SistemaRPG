package com.rpg.combat.observer;

import com.rpg.combat.model.CombatEntity;

/**
 * Padrão Observer: Interface para entidades que querem ser notificadas sobre eventos de combate.
 */
public interface CombatObserver {
    void update(String event, CombatEntity entity);
}
