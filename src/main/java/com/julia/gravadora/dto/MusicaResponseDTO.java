package com.julia.gravadora.dto;

public record MusicaResponseDTO(
        Long id,
        String titulo,
        Integer duracaoSegundos,
        String nomeArtista,
        String nomeEstilo
) {
}
