package com.example.exemplo.service;

import com.example.exemplo.dto.SalaRequestDTO;
import com.example.exemplo.dto.SalaResponseDTO;
import com.example.exemplo.entity.Sala;
import com.example.exemplo.exception.RecursoNaoEncontradoException;
import com.example.exemplo.repository.SalaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalaService {

    private final SalaRepository salaRepository; // Repository: quem acessa o banco por mim

    // o Spring "entrega" o repository aqui sozinho (injeção de dependência)
    public SalaService(SalaRepository salaRepository) {
        this.salaRepository = salaRepository;
    }

    // POST /salas
    public SalaResponseDTO cadastrar(SalaRequestDTO dto) {
        Sala sala = new Sala();                 // 1. cria uma sala vazia
        sala.setNome(dto.nome());               // 2. copia os dados da comanda
        sala.setLocalizacao(dto.localizacao());
        sala.setCapacidade(dto.capacidade());
        sala.setAtiva(dto.ativa());

        Sala salva = salaRepository.save(sala); // 3. salva no banco (o id é gerado aqui)
        return SalaResponseDTO.fromEntity(salva); // 4. devolve o "prato pronto"
    }

    // GET /salas
    public List<SalaResponseDTO> listar() {
        return salaRepository.findAll()          // pega todas as salas do banco
                .stream()                         // passa uma por uma...
                .map(SalaResponseDTO::fromEntity) // ...convertendo cada uma em DTO
                .toList();                        // e junta tudo numa lista
    }

    // GET /salas/{id}
    public SalaResponseDTO buscarPorId(Long id) {
        Sala sala = buscarEntidade(id);
        return SalaResponseDTO.fromEntity(sala);
    }

    // metodo "ajudante": busca a sala ou grita que não achou
    public Sala buscarEntidade(Long id) {
        return salaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Sala não encontrada"));
    }
}
