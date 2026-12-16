package com.julia.gravadora.service;

import com.julia.gravadora.dto.MusicaRequestDTO;
import com.julia.gravadora.dto.MusicaResponseDTO;
import com.julia.gravadora.model.Artista;
import com.julia.gravadora.model.EstiloMusical;
import com.julia.gravadora.model.Musica;
import com.julia.gravadora.repository.MusicaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MusicaService {

    private final MusicaRepository musicaRepository;
    private final ArtistaService artistaService;
    private final EstiloMusicalService estiloService;

    public MusicaResponseDTO cadastrar(MusicaRequestDTO dto) {
        Artista artista = artistaService.buscarEntidadePorId(dto.artistaId());
        EstiloMusical estilo = estiloService.buscarEntidadePorId(dto.estiloMusicalId());

        Musica musica = new Musica();
        musica.setTitulo(dto.titulo());
        musica.setDuracaoSegundos(dto.duracaoSegundos());
        musica.setArtista(artista);
        musica.setEstiloMusical(estilo);

        Musica salva = musicaRepository.save(musica);
        return toResponseDTO(salva);
    }

    public List<MusicaResponseDTO> listarTodos() {
        return musicaRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public MusicaResponseDTO buscarPorId(Long id) {
        Musica musica = buscarEntidadePorId(id);
        return toResponseDTO(musica);
    }

    public MusicaResponseDTO atualizar(Long id, MusicaRequestDTO dto) {
        Musica musica = buscarEntidadePorId(id);
        Artista artista = artistaService.buscarEntidadePorId(dto.artistaId());
        EstiloMusical estilo = estiloService.buscarEntidadePorId(dto.estiloMusicalId());

        musica.setTitulo(dto.titulo());
        musica.setDuracaoSegundos(dto.duracaoSegundos());
        musica.setArtista(artista);
        musica.setEstiloMusical(estilo);

        Musica atualizada = musicaRepository.save(musica);
        return toResponseDTO(atualizada);
    }

    public void deletar(Long id) {
        Musica musica = buscarEntidadePorId(id);
        musicaRepository.delete(musica);
    }

    private Musica buscarEntidadePorId(Long id) {
        return musicaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Música não encontrada com ID: " + id));
    }

    private MusicaResponseDTO toResponseDTO(Musica musica) {
        return new MusicaResponseDTO(
                musica.getId(),
                musica.getTitulo(),
                musica.getDuracaoSegundos(),
                musica.getArtista().getNome(),
                musica.getEstiloMusical().getNome()
        );
    }
}