package com.julia.gravadora.dto;

import jakarta.validation.constraints.NotBlank;

public record ArtistaRequestDTO(
        @NotBlank(message = "O nome do artista é obrigatório")
        String nome,

        String nacionalidade
) {
}
