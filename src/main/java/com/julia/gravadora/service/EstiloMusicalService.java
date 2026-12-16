package com.julia.gravadora.service;

import com.julia.gravadora.dto.EstiloMusicalRequestDTO;
import com.julia.gravadora.dto.EstiloMusicalResponseDTO;
import com.julia.gravadora.model.EstiloMusical;
import com.julia.gravadora.repository.EstiloMusicalRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EstiloMusicalService {

    private final EstiloMusicalRepository estiloRepository;

    public EstiloMusicalResponseDTO cadastrar(EstiloMusicalRequestDTO dto) {
        EstiloMusical estilo = new EstiloMusical();
        estilo.setNome(dto.nome());

        EstiloMusical salvo = estiloRepository.save(estilo);
        return toResponseDTO(salvo);
    }

    public List<EstiloMusicalResponseDTO> listarTodos() {
        return estiloRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public EstiloMusicalResponseDTO buscarPorId(Long id) {
        EstiloMusical estilo = buscarEntidadePorId(id);
        return toResponseDTO(estilo);
    }

    public EstiloMusicalResponseDTO atualizar(Long id, EstiloMusicalRequestDTO dto) {
        EstiloMusical estilo = buscarEntidadePorId(id);
        estilo.setNome(dto.nome());

        EstiloMusical atualizado = estiloRepository.save(estilo);
        return toResponseDTO(atualizado);
    }

    public void deletar(Long id) {
        EstiloMusical estilo = buscarEntidadePorId(id);
        estiloRepository.delete(estilo);
    }

    // Método auxiliar usado aqui e no MusicaService
    public EstiloMusical buscarEntidadePorId(Long id) {
        return estiloRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Estilo musical não encontrado com ID: " + id));
    }

    private EstiloMusicalResponseDTO toResponseDTO(EstiloMusical estilo) {
        return new EstiloMusicalResponseDTO(
                estilo.getId(),
                estilo.getNome()
        );
    }
}