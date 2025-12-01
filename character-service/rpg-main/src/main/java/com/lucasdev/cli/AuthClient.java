package com.lucasdev.cli;

import com.lucasdev.cli.dto.LoginRequest;
import com.lucasdev.cli.dto.LoginResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class AuthClient {

    private final WebClient webClient;
    private String jwtToken; // Para armazenar o token JWT

    public AuthClient(@Value("${service.auth.url}") String baseUrl) {
        this.webClient = WebClient.builder().baseUrl(baseUrl).build();
    }

    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    public String login(String username, String password) {
        LoginResponse response = webClient.post()
                .uri("/login")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(new LoginRequest(username, password))
                .retrieve()
                .bodyToMono(LoginResponse.class)
                .block();
        
        if (response != null) {
            this.jwtToken = response.getToken();
            return this.jwtToken;
        }
        return null;
    }

    public void register(String username, String password) {
        webClient.post()
                .uri("/register")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(new LoginRequest(username, password))
                .retrieve()
                .toBodilessEntity()
                .block();
    }
}
