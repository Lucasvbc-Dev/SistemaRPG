package com.rpg.character.service;

import com.rpg.character.model.InventoryItem;
import com.rpg.character.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementação do padrão Proxy.
 * Controla o acesso ao repositório de inventário, simulando um controle de acesso
 * ou cache para objetos de alto custo (como mencionado no requisito).
 */
@Service
public class InventoryProxyService {

    @Autowired
    private InventoryRepository inventoryRepository;

    // Simula um controle de acesso ou cache
    public List<InventoryItem> getInventory(Long characterId, Long userId) {
        // Lógica de controle de acesso: verifica se o userId tem permissão para ver o inventário do characterId
        // Por simplicidade, vamos apenas retornar o inventário, mas o ponto de controle é aqui.
        System.out.println("Proxy: Acessando inventário do personagem " + characterId + " para o usuário " + userId);
        return inventoryRepository.findByCharacterId(characterId);
    }

    public InventoryItem saveItem(InventoryItem item) {
        // Lógica de auditoria ou validação antes de salvar
        return inventoryRepository.save(item);
    }
}
