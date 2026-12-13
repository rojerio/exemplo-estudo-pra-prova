package com.example.exemplo.controller;

import com.example.exemplo.dto.SalaRequestDTO;
import com.example.exemplo.dto.SalaResponseDTO;
import com.example.exemplo.service.SalaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController            // "sou um garçom de API REST: respondo em JSON"
@RequestMapping("/salas")  // todas as rotas daqui começam com /salas
public class SalaController {

    // Controller não fala com o banco; ele repassa para o Service
    private final SalaService salaService;

    public SalaController(SalaService salaService) {
        this.salaService = salaService;
    }

    // POST /salas → cadastra uma sala
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)  // responde 201 em vez de 200
    public SalaResponseDTO cadastrar(@RequestBody @Valid SalaRequestDTO dto) {
        return salaService.cadastrar(dto);
    }

    // GET /salas → lista todas
    @GetMapping
    public List<SalaResponseDTO> listar() {
        return salaService.listar();
    }

    // GET /salas/1 → busca a sala de id 1
    @GetMapping("/{id}")
    public SalaResponseDTO buscarPorId(@PathVariable Long id) {
        return salaService.buscarPorId(id);
    }
}