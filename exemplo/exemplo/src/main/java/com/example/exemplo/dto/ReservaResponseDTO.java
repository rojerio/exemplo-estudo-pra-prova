package com.example.exemplo.dto;

import com.example.exemplo.entity.Reserva;
import com.example.exemplo.entity.StatusReserva;
import java.time.LocalDateTime;

public record ReservaResponseDTO(
        Long id,
        String responsavel,
        String emailResponsavel,
        Integer quantidadeParticipantes,
        LocalDateTime dataHoraInicio,
        LocalDateTime dataHoraFim,
        String finalidade,
        StatusReserva status,
        SalaResumoDTO sala      // um DTO dentro do outro
) {
    public static ReservaResponseDTO fromEntity(Reserva reserva) {
        return new ReservaResponseDTO(
                reserva.getId(),
                reserva.getResponsavel(),
                reserva.getEmailResponsavel(),
                reserva.getQuantidadeParticipantes(),
                reserva.getDataHoraInicio(),
                reserva.getDataHoraFim(),
                reserva.getFinalidade(),
                reserva.getStatus(),
                SalaResumoDTO.fromEntity(reserva.getSala())  // converte a sala também
        );
    }
}