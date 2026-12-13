package com.example.exemplo.controller;

import com.example.exemplo.dto.ReservaCanceladaDTO;
import com.example.exemplo.dto.ReservaRequestDTO;
import com.example.exemplo.dto.ReservaResponseDTO;
import com.example.exemplo.entity.StatusReserva;
import com.example.exemplo.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    // POST /reservas → cadastra
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservaResponseDTO cadastrar(@RequestBody @Valid ReservaRequestDTO dto) {
        return reservaService.cadastrar(dto);
    }

    // GET /reservas?salaId=1&status=AGENDADA → lista (os filtros são opcionais)
    @GetMapping
    public List<ReservaResponseDTO> listar(@RequestParam(required = false) Long salaId, @RequestParam(required = false) StatusReserva status) {
        return reservaService.listar(salaId, status);
    }

    // GET /reservas/1 → busca uma
    @GetMapping("/{id}")
    public ReservaResponseDTO buscarPorId(@PathVariable Long id) {

        return reservaService.buscarPorId(id);
    }

    // PUT /reservas/1 → atualiza (o cliente manda todos os dados)
    @PutMapping("/{id}")
    public ReservaResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid ReservaRequestDTO dto) {
        return reservaService.atualizar(id, dto);
    }

    // PATCH /reservas/1/cancelamento → só muda o status (sem corpo)
    @PatchMapping("/{id}/cancelamento")
    public ReservaCanceladaDTO cancelar(@PathVariable Long id) {
        return reservaService.cancelar(id);
    }
}