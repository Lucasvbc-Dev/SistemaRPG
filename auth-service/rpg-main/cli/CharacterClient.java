package com.lucasdev.cli;

import com.lucasdev.cli.dto.CharacterRequest;
import com.lucasdev.cli.dto.CharacterResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Component
public class CharacterClient {

    private final WebClient webClient;
    private final AuthClient authClient;

    public CharacterClient(@Value("${service.character.url}") String baseUrl, AuthClient authClient) {
        this.authClient = authClient;
        this.webClient = WebClient.builder().baseUrl(baseUrl).build();
    }

    public CharacterResponse createCharacter(String name, String type) {
        return webClient.post()
                .uri("/")
                .contentType(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer " + authClient.getJwtToken())
                .bodyValue(new CharacterRequest(name, type))
                .retrieve()
                .bodyToMono(CharacterResponse.class)
                .block();
    }

    public List<CharacterResponse> listCharacters() {
        return webClient.get()
                .uri("/")
                .header("Authorization", "Bearer " + authClient.getJwtToken())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<CharacterResponse>>() {})
                .block();
    }
}
