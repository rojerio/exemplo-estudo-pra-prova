package com.example.exemplo.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public record ReservaRequestDTO(

        @NotBlank(message = "O nome do responsável é obrigatório")
        String responsavel,

        @NotBlank(message = "O e-mail do responsável é obrigatório")
        @Email(message = "E-mail em formato inválido")
        String emailResponsavel,

        @NotNull(message = "A quantidade de participantes é obrigatória")
        @Positive(message = "A quantidade de participantes deve ser maior que zero")
        Integer quantidadeParticipantes,

        @NotNull(message = "A data e hora de início são obrigatórias")
        LocalDateTime dataHoraInicio,

        @NotNull(message = "A data e hora de término são obrigatórias")
        LocalDateTime dataHoraFim,

        @NotBlank(message = "A finalidade é obrigatória")
        String finalidade,

        @NotNull(message = "A sala é obrigatória")
        Long salaId   // a sala vem só pelo ID, como pede o enunciado
) {}