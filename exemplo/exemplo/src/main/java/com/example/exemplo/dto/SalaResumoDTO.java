package com.example.exemplo.dto;

import com.example.exemplo.entity.Sala;

public record SalaResumoDTO(Long id, String nome, String localizacao) {

    public static SalaResumoDTO fromEntity(Sala sala) {
        return new SalaResumoDTO(sala.getId(), sala.getNome(), sala.getLocalizacao());
    }
}