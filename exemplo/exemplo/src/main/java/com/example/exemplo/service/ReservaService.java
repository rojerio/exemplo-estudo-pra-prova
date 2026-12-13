package com.example.exemplo.service;

import com.example.exemplo.dto.ReservaCanceladaDTO;
import com.example.exemplo.dto.ReservaRequestDTO;
import com.example.exemplo.dto.ReservaResponseDTO;
import com.example.exemplo.entity.Reserva;
import com.example.exemplo.entity.Sala;
import com.example.exemplo.entity.StatusReserva;
import com.example.exemplo.exception.ConflitoException;
import com.example.exemplo.exception.RecursoNaoEncontradoException;
import com.example.exemplo.exception.RegraNegocioException;
import com.example.exemplo.repository.ReservaRepository;
import com.example.exemplo.repository.SalaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservaService {

    // Dois "estoquistas": um para reservas e outro para salas
    private final ReservaRepository reservaRepository;
    private final SalaRepository salaRepository;

    public ReservaService(ReservaRepository reservaRepository, SalaRepository salaRepository) {
        this.reservaRepository = reservaRepository;
        this.salaRepository = salaRepository;
    }

    // ==================== POST /reservas ====================
    public ReservaResponseDTO cadastrar(ReservaRequestDTO dto) {
        Sala sala = buscarSala(dto.salaId());       // a sala existe?
        validarRegras(dto, sala, null);             // null = não tem reserva para ignorar

        Reserva reserva = new Reserva();
        preencherDados(reserva, dto, sala);
        reserva.setStatus(StatusReserva.AGENDADA);  // status inicial automático

        return ReservaResponseDTO.fromEntity(reservaRepository.save(reserva));
    }

    // ==================== GET /reservas (com filtros opcionais) ====================
    public List<ReservaResponseDTO> listar(Long salaId, StatusReserva status) {
        List<Reserva> reservas;

        if (salaId != null && status != null) {
            reservas = reservaRepository.findBySalaIdAndStatus(salaId, status);
        } else if (salaId != null) {
            reservas = reservaRepository.findBySalaId(salaId);
        } else if (status != null) {
            reservas = reservaRepository.findByStatus(status);
        } else {
            reservas = reservaRepository.findAll();
        }

        return reservas.stream().map(ReservaResponseDTO::fromEntity).toList();
    }

    // ==================== GET /reservas/{id} ====================
    public ReservaResponseDTO buscarPorId(Long id) {
        return ReservaResponseDTO.fromEntity(buscarReserva(id));
    }

    // ==================== PUT /reservas/{id} ====================
    public ReservaResponseDTO atualizar(Long id, ReservaRequestDTO dto) {
        Reserva reserva = buscarReserva(id);        // a reserva existe?
        Sala sala = buscarSala(dto.salaId());       // a sala existe?
        validarRegras(dto, sala, id);               // passa o id para ignorar ela mesma

        preencherDados(reserva, dto, sala);         // o id e o status ficam iguais
        return ReservaResponseDTO.fromEntity(reservaRepository.save(reserva));
    }

    // ==================== PATCH /reservas/{id}/cancelamento ====================
    public ReservaCanceladaDTO cancelar(Long id) {
        Reserva reserva = buscarReserva(id);

        if (reserva.getStatus() == StatusReserva.CANCELADA) {
            throw new ConflitoException("A reserva já está cancelada");
        }
        if (reserva.getStatus() == StatusReserva.CONCLUIDA) {
            throw new ConflitoException("Uma reserva concluída não pode ser cancelada");
        }

        reserva.setStatus(StatusReserva.CANCELADA);
        return ReservaCanceladaDTO.fromEntity(reservaRepository.save(reserva));
    }

    // ==================== MÉTODOS AJUDANTES ====================

    // Todas as regras do cadastro e da atualização, num lugar só
    private void validarRegras(ReservaRequestDTO dto, Sala sala, Long idIgnorado) {
        // 1. Sala ativa
        if (!sala.getAtiva()) {
            throw new RegraNegocioException("A sala está inativa para novas reservas");
        }

        // 2. Capacidade
        if (dto.quantidadeParticipantes() > sala.getCapacidade()) {
            throw new RegraNegocioException("A quantidade de participantes excede a capacidade da sala");
        }

        // 3. Período válido: o início tem que ser ANTES do fim
        if (!dto.dataHoraInicio().isBefore(dto.dataHoraFim())) {
            throw new RegraNegocioException("A data/hora de início deve ser anterior à de término");
        }

        // 4. Conflito de horário (busca no banco as AGENDADAS da mesma sala)
        List<Reserva> agendadas = reservaRepository.findBySalaIdAndStatus(sala.getId(), StatusReserva.AGENDADA);

        for (Reserva r : agendadas) {
            if (r.getId().equals(idIgnorado)) {
                continue;  // é a própria reserva sendo atualizada: pula
            }

            boolean cruza = r.getDataHoraInicio().isBefore(dto.dataHoraFim())   // começa antes da nova terminar
                    && r.getDataHoraFim().isAfter(dto.dataHoraInicio());   // e termina depois da nova começar

            if (cruza) {
                throw new ConflitoException("Já existe uma reserva agendada para esta sala nesse horário");
            }
        }
    }

    // Copia os dados do DTO para a Entity (usado no cadastro e na atualização)
    private void preencherDados(Reserva reserva, ReservaRequestDTO dto, Sala sala) {
        reserva.setResponsavel(dto.responsavel());
        reserva.setEmailResponsavel(dto.emailResponsavel());
        reserva.setQuantidadeParticipantes(dto.quantidadeParticipantes());
        reserva.setDataHoraInicio(dto.dataHoraInicio());
        reserva.setDataHoraFim(dto.dataHoraFim());
        reserva.setFinalidade(dto.finalidade());
        reserva.setSala(sala);
    }

    private Sala buscarSala(Long salaId) {
        return salaRepository.findById(salaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Sala não encontrada"));
    }

    private Reserva buscarReserva(Long id) {
        return reservaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Reserva não encontrada"));
    }
}