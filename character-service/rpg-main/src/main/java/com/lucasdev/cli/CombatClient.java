package com.lucasdev.cli;

import com.lucasdev.cli.dto.CombatRequest;
import com.lucasdev.cli.dto.CombatResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class CombatClient {

    private final WebClient webClient;
    private final AuthClient authClient;

    public CombatClient(@Value("${service.combat.url}") String baseUrl, AuthClient authClient) {
        this.authClient = authClient;
        this.webClient = WebClient.builder().baseUrl(baseUrl).build();
    }

    public CombatResponse startCombat(Long characterId) {
        return webClient.post()
                .uri("/start")
                .contentType(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer " + authClient.getJwtToken())
                .bodyValue(new CombatRequest(characterId))
                .retrieve()
                .bodyToMono(CombatResponse.class)
                .block();
    }
}
