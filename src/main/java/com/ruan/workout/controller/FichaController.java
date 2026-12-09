package com.ruan.workout.controller;

import com.ruan.workout.domain.ficha.dto.CriarFichaRequestDTO;
import com.ruan.workout.domain.ficha.dto.NovaFichaRequestDTO;
import com.ruan.workout.domain.ficha.dto.RotinaResponseDTO;
import com.ruan.workout.domain.ficha.service.FichaService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/fichas")
public class FichaController {
    private FichaService fichaService;

    @PostMapping()
    public ResponseEntity<RotinaResponseDTO> montarFicha(@RequestBody @Valid CriarFichaRequestDTO dto) {
        var ficha = fichaService.montarFicha(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ficha);
    }

    @GetMapping("/listar/{idUsuario}")
    public ResponseEntity<List<RotinaResponseDTO>> listarFicha(@PathVariable Long idUsuario) {
        var fichas = fichaService.listarPorUsuario(idUsuario);
        return ResponseEntity.ok(fichas);
    }

    @GetMapping("/{idRotina}")
    public ResponseEntity<RotinaResponseDTO> rotinaTreino(@PathVariable Long idRotina) {
        var ficha = fichaService.buscarPorId(idRotina);
        return ResponseEntity.ok(ficha);
    }

    @PutMapping("/{idRotina}")
    public ResponseEntity<RotinaResponseDTO> editarRotina(@PathVariable Long idRotina, @RequestBody NovaFichaRequestDTO dto) {
        RotinaResponseDTO rotinaAtualizada = fichaService.editarRotina(idRotina, dto);
        return ResponseEntity.ok(rotinaAtualizada);
    }

    @DeleteMapping("/{idRotina}")
    public ResponseEntity<Void> deletarFicha(@PathVariable Long idRotina) {
        fichaService.deletarFicha(idRotina);
        return ResponseEntity.noContent().build();
    }
}
