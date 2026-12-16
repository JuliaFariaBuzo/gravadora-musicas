package com.julia.gravadora.controller;
import com.julia.gravadora.dto.MusicaRequestDTO;
import com.julia.gravadora.dto.MusicaResponseDTO;
import com.julia.gravadora.service.MusicaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/musicas")
@RequiredArgsConstructor
public class MusicaController {

    private final MusicaService musicaService;

    @PostMapping
    public ResponseEntity<MusicaResponseDTO> cadastrar(@RequestBody @Valid MusicaRequestDTO dto) {
        MusicaResponseDTO criada = musicaService.cadastrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criada);
    }

    @GetMapping
    public ResponseEntity<List<MusicaResponseDTO>> listarTodos() {
        return ResponseEntity.ok(musicaService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MusicaResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(musicaService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MusicaResponseDTO> atualizar(@PathVariable Long id,
                                                       @RequestBody @Valid MusicaRequestDTO dto) {
        return ResponseEntity.ok(musicaService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        musicaService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
