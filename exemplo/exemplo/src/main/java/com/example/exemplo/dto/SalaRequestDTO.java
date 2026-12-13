package com.example.exemplo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record SalaRequestDTO(

        @NotBlank(message = "O nome da sala é obrigatorio")
        String nome,

        @NotBlank(message = "A localização é obrigatório")
        String localizacao,

        @NotNull(message = "A capacidade é obrigatorio")
        @Positive(message = "A capacidade deve ser maior que zero")
        Integer capacidade,

        @NotNull(message = "Informe se a sala está ativa")
        Boolean ativa
) {
}
