package com.julia.gravadora.dto;

import jakarta.validation.constraints.NotBlank;

public record EstiloMusicalRequestDTO(
        @NotBlank(message = "O estilo musical é obrigatório")
        String nome
) {
}
