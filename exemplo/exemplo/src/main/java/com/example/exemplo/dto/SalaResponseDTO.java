package com.example.exemplo.dto;

import com.example.exemplo.entity.Sala;

public record SalaResponseDTO(
        Long id,
        String nome,
        String localizacao,
        Integer capacidade,
        Boolean ativa
) {
    // Converte a Entity (do banco) no DTO (o que a API devolve)
    public static SalaResponseDTO fromEntity(Sala sala) {
        return new SalaResponseDTO(
                sala.getId(),
                sala.getNome(),
                sala.getLocalizacao(),
                sala.getCapacidade(),
                sala.getAtiva()
        );
    }
}