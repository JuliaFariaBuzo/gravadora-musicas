package com.julia.gravadora.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record MusicaRequestDTO(
        @NotBlank(message = "O título da musica é obrigatório")
        String titulo,

        @NotNull(message = "A duração é obrigatória")
        @Positive(message = "A duração deve ser maior que zero")
        Integer duracaoSegundos,

        @NotNull(message = "O ID do artista é obrigatório")
        Long artistaId,

        @NotNull(message = "O ID do estilo musical é obrigatório")
        Long estiloMusicalId
) {
}
