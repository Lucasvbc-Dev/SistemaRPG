package com.rpg.combat.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.rpg.combat.observer.CombatObserver;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa uma partida de combate.
 * Atua como o Subject no padrão Observer.
 */
@Data
public class CombatMatch {
    private Long id;
    private List<CombatEntity> participants;
    private List<String> combatLog;

    @JsonIgnore  // ← ADICIONE ESTA LINHA
    private List<CombatObserver> observers;

    public CombatMatch(Long id, List<CombatEntity> participants) {
        this.id = id;
        this.participants = participants;
        this.combatLog = new ArrayList<>();
        this.observers = new ArrayList<>();
    }

    public void attach(CombatObserver observer) {
        observers.add(observer);
    }

    public void detach(CombatObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(String event, CombatEntity entity) {
        for (CombatObserver observer : observers) {
            observer.update(event, entity);
        }
    }

    public void addLogEntry(String entry) {
        combatLog.add(entry);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<CombatEntity> getParticipants() {
        return participants;
    }

    public void setParticipants(List<CombatEntity> participants) {
        this.participants = participants;
    }

    public List<String> getCombatLog() {
        return combatLog;
    }

    public void setCombatLog(List<String> combatLog) {
        this.combatLog = combatLog;
    }

    public List<CombatObserver> getObservers() {
        return observers;
    }

    public void setObservers(List<CombatObserver> observers) {
        this.observers = observers;
    }
}