package com.example.exemplo.dto;

import com.example.exemplo.entity.Reserva;
import com.example.exemplo.entity.StatusReserva;

public record ReservaCanceladaDTO(Long id, String responsavel, StatusReserva status) {

    public static ReservaCanceladaDTO fromEntity(Reserva reserva) {
        return new ReservaCanceladaDTO(reserva.getId(), reserva.getResponsavel(), reserva.getStatus());
    }
}