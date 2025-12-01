package com.lucasdev.cli.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CombatResponse {
    private String matchId;
    private String status;
    private String log;
}
