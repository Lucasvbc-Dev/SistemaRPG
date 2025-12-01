package com.lucasdev.cli;

import com.lucasdev.cli.dto.CharacterResponse;
import com.lucasdev.cli.dto.CombatResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.List;
import java.util.Scanner;

@Component
public class MenuPrincipal {

    private final Scanner scanner = new Scanner(System.in);
    private final AuthClient authClient;
    private final CharacterClient characterClient;
    private final CombatClient combatClient;

    public MenuPrincipal(AuthClient authClient, CharacterClient characterClient, CombatClient combatClient) {
        this.authClient = authClient;
        this.characterClient = characterClient;
        this.combatClient = combatClient;
    }

    public void iniciar() {
        boolean executando = true;
        while (executando) {
            exibirMenu();
            try {
                String linha = scanner.nextLine();
                if (linha.isEmpty()) continue;
                int escolha = Integer.parseInt(linha);
                executando = processarEscolha(escolha);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
            } catch (WebClientResponseException e) {
                System.out.println("Erro de Serviço: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
            } catch (Exception e) {
                System.out.println("Ocorreu um erro inesperado: " + e.getMessage());
            }
        }
        System.out.println("Saindo do RPG Terminal. Até mais!");
    }

    private void exibirMenu() {
        String status = authClient.getJwtToken() != null ? "Logado" : "Deslogado";
        System.out.println("\n=== RPG TERMINAL (Status: " + status + ") ===");
        System.out.println("1 - Login");
        System.out.println("2 - Registrar");
        System.out.println("3 - Criar Personagem");
        System.out.println("4 - Listar Personagens");
        System.out.println("5 - Entrar em Combate");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
    }

    private boolean processarEscolha(int escolha) {
        switch (escolha) {
            case 1:
                fazerLogin();
                break;
            case 2:
                fazerRegistro();
                break;
            case 3:
                criarPersonagem();
                break;
            case 4:
                listarPersonagens();
                break;
            case 5:
                entrarEmCombate();
                break;
            case 0:
                return false; // Sair do loop
            default:
                System.out.println("Opção inválida. Tente novamente.");
        }
        return true; // Continuar no loop
    }

    private void fazerLogin() {
        System.out.print("Usuário: ");
        String username = scanner.nextLine();
        System.out.print("Senha: ");
        String password = scanner.nextLine();
        try {
            String token = authClient.login(username, password);
            if (token != null) {
                System.out.println("Login bem-sucedido! Token JWT obtido.");
            } else {
                System.out.println("Falha no login. Verifique suas credenciais.");
            }
        } catch (WebClientResponseException e) {
            System.out.println("Falha no login. Erro: " + e.getResponseBodyAsString());
        } catch (Exception e) {
            System.out.println("Erro ao tentar fazer login: " + e.getMessage());
        }
    }

    private void fazerRegistro() {
        System.out.print("Novo Usuário: ");
        String username = scanner.nextLine();
        System.out.print("Nova Senha: ");
        String password = scanner.nextLine();
        try {
            authClient.register(username, password);
            System.out.println("Registro bem-sucedido! Agora você pode fazer login.");
        } catch (WebClientResponseException e) {
            System.out.println("Falha no registro. Erro: " + e.getResponseBodyAsString());
        } catch (Exception e) {
            System.out.println("Erro ao tentar registrar: " + e.getMessage());
        }
    }

    private void criarPersonagem() {
        if (authClient.getJwtToken() == null) {
            System.out.println("Você precisa estar logado para criar um personagem.");
            return;
        }
        System.out.print("Nome do Personagem: ");
        String name = scanner.nextLine();
        System.out.print("Tipo do Personagem (Ex: Warrior, Mage, Archer): ");
        String type = scanner.nextLine();
        try {
            CharacterResponse newChar = characterClient.createCharacter(name, type);
            System.out.println("Personagem criado com sucesso! ID: " + newChar.getId() + ", Nome: " + newChar.getName());
        } catch (WebClientResponseException e) {
            System.out.println("Erro ao criar personagem. Erro: " + e.getResponseBodyAsString());
        } catch (Exception e) {
            System.out.println("Erro ao criar personagem: " + e.getMessage());
        }
    }

    private void listarPersonagens() {
        if (authClient.getJwtToken() == null) {
            System.out.println("Você precisa estar logado para listar personagens.");
            return;
        }
        try {
            List<CharacterResponse> characters = characterClient.listCharacters();
            if (characters == null || characters.isEmpty()) {
                System.out.println("Nenhum personagem encontrado.");
            } else {
                System.out.println("\n--- Seus Personagens ---");
                characters.forEach(c -> System.out.printf("ID: %d | Nome: %s | Tipo: %s | Nível: %d | HP: %d%n",
                        c.getId(), c.getName(), c.getType(), c.getLevel(), c.getHealth()));
                System.out.println("------------------------");
            }
        } catch (WebClientResponseException e) {
            System.out.println("Erro ao listar personagens. Erro: " + e.getResponseBodyAsString());
        } catch (Exception e) {
            System.out.println("Erro ao listar personagens: " + e.getMessage());
        }
    }

    private void entrarEmCombate() {
        if (authClient.getJwtToken() == null) {
            System.out.println("Você precisa estar logado para entrar em combate.");
            return;
        }
        System.out.print("ID do Personagem para Combate: ");
        try {
            Long characterId = Long.parseLong(scanner.nextLine());
            CombatResponse combat = combatClient.startCombat(characterId);
            System.out.println("\n--- Combate Iniciado ---");
            System.out.println("ID da Partida: " + combat.getMatchId());
            System.out.println("Status: " + combat.getStatus());
            System.out.println("Log: " + combat.getLog());
            System.out.println("------------------------");
        } catch (NumberFormatException e) {
            System.out.println("ID do personagem inválido. Por favor, digite um número.");
        } catch (WebClientResponseException e) {
            System.out.println("Erro ao iniciar combate. Erro: " + e.getResponseBodyAsString());
        } catch (Exception e) {
            System.out.println("Erro ao iniciar combate: " + e.getMessage());
        }
    }
}
