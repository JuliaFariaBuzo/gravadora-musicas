package com.julia.gravadora.dto;

import jakarta.validation.constraints.NotBlank;

public record EstiloMusicalRecordDTO(
        @NotBlank(message = "O estilo musical é obrigatório")
        String nome
) {
}
