package com.example.exemplo.repository;

import com.example.exemplo.entity.Reserva;
import com.example.exemplo.entity.StatusReserva;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    // O Spring monta a busca sozinho pelo nome do mEtodo
    List<Reserva> findBySalaId(Long salaId);
    List<Reserva> findByStatus(StatusReserva status);
    List<Reserva> findBySalaIdAndStatus(Long salaId, StatusReserva status);
}