package com.rpg.character.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.Arrays;

/**
 * Configuração CORS para o Character Service
 *
 * INSTRUÇÕES DE USO:
 * 1. Crie a pasta: character-service/src/main/java/com/rpg/character/config/
 * 2. Copie este arquivo para: character-service/src/main/java/com/rpg/character/config/CorsConfig.java
 * 3. Reinicie o character-service no IntelliJ
 * 4. O erro de CORS será resolvido
 */
@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();

        // Permite requisições de qualquer origem (desenvolvimento)
        config.setAllowCredentials(true);
        config.addAllowedOriginPattern("*");

        // Permite todos os headers
        config.addAllowedHeader("*");

        // Permite todos os métodos HTTP
        config.addAllowedMethod("*");

        // Expõe headers de resposta
        config.setExposedHeaders(Arrays.asList("Authorization", "Content-Type"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }
}
