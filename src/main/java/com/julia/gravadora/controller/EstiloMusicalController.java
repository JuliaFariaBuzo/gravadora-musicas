package com.julia.gravadora.controller;
import com.julia.gravadora.dto.EstiloMusicalRequestDTO;
import com.julia.gravadora.dto.EstiloMusicalResponseDTO;
import com.julia.gravadora.service.EstiloMusicalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estilos")
@RequiredArgsConstructor
public class EstiloMusicalController {

    private final EstiloMusicalService estiloService;

    @PostMapping
    public ResponseEntity<EstiloMusicalResponseDTO> cadastrar(@RequestBody @Valid EstiloMusicalRequestDTO dto) {
        EstiloMusicalResponseDTO criado = estiloService.cadastrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @GetMapping
    public ResponseEntity<List<EstiloMusicalResponseDTO>> listarTodos() {
        return ResponseEntity.ok(estiloService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstiloMusicalResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(estiloService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EstiloMusicalResponseDTO> atualizar(@PathVariable Long id,
                                                              @RequestBody @Valid EstiloMusicalRequestDTO dto) {
        return ResponseEntity.ok(estiloService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        estiloService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
