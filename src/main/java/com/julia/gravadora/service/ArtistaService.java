package com.julia.gravadora.service;

import com.julia.gravadora.dto.ArtistaRequestDTO;
import com.julia.gravadora.dto.ArtistaResponseDTO;
import com.julia.gravadora.model.Artista;
import com.julia.gravadora.repository.ArtistaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArtistaService {

    private final ArtistaRepository artistaRepository;

    public ArtistaResponseDTO cadastrar(ArtistaRequestDTO dto) {
        Artista artista = new Artista();
        artista.setNome(dto.nome());
        artista.setNacionalidade(dto.nacionalidade());

        Artista salvo = artistaRepository.save(artista);
        return toResponseDTO(salvo);
    }

    public List<ArtistaResponseDTO> listarTodos(){
        return artistaRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public ArtistaResponseDTO buscarPorId(Long id) {
        Artista artista = buscarEntidadePorId(id);
        return toResponseDTO(artista);
    }

    public ArtistaResponseDTO atualizar(Long id, ArtistaRequestDTO dto) {
        Artista artista = buscarEntidadePorId(id);
        artista.setNome(dto.nome());
        artista.setNacionalidade(dto.nacionalidade());

        Artista atualizado = artistaRepository.save(artista);
        return toResponseDTO(atualizado);
    }

    public void deletar(Long id) {
        Artista artista = buscarEntidadePorId(id);
        artistaRepository.delete(artista);
    }

    // Método auxiliar usado aqui e também no MusicaService
    public Artista buscarEntidadePorId(Long id) {
        return artistaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Artista não encontrado com ID: " + id));
    }

    private ArtistaResponseDTO toResponseDTO(Artista artista) {
        return new ArtistaResponseDTO(
                artista.getId(),
                artista.getNome(),
                artista.getNacionalidade()
        );
    }
}
