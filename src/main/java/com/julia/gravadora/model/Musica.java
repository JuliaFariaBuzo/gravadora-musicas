package com.julia.gravadora.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "musicas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Musica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private Integer duracaoSegundos;

    @ManyToOne
    @JoinColumn(name="artista_id", nullable = false)
    private Artista artista;

    @ManyToOne
    @JoinColumn(name = "estilo_musical_id", nullable = false)
    private EstiloMusical estiloMusical;
}
