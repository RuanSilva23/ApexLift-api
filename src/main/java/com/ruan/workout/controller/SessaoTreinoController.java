package com.ruan.workout.controller;

import com.ruan.workout.domain.serietreino.dto.EditarSerieDTO;
import com.ruan.workout.domain.serietreino.dto.SerieTreinoRequestDTO;
import com.ruan.workout.domain.serietreino.dto.SerieTreinoResponseDTO;
import com.ruan.workout.domain.sessao.dto.SessaoTreinoResponseDTO;
import com.ruan.workout.domain.sessao.service.SessaoTreinoService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/treinos")
@AllArgsConstructor
public class SessaoTreinoController {
    private SessaoTreinoService treinoService;

    @PostMapping("/iniciar/{idUsuario}")
    public ResponseEntity<SessaoTreinoResponseDTO> iniciarSessaoTreino(@PathVariable Long idUsuario, @RequestParam(required = false) Long idRotina) {
        var response = treinoService.iniciarSessaoTreino(idUsuario, idRotina);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/salvar-serie")
    public ResponseEntity<SerieTreinoResponseDTO> salvarSerie(@RequestBody SerieTreinoRequestDTO dto){
        var response = treinoService.salvaSerie(dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/historico/{idUsuario}")
    public ResponseEntity<List<SessaoTreinoResponseDTO>> historicoSessao(@PathVariable Long idUsuario) {
        var response = treinoService.historicoSessoes(idUsuario);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/historico/{idUsuario}/exercicio/{idExercicio}")
    public ResponseEntity<List<SerieTreinoResponseDTO>> historicoExercicio(@PathVariable Long idUsuario, @PathVariable Long  idExercicio) {
        var response = treinoService.historicoSeries(idUsuario, idExercicio);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/serie/{idSerie}")
    public ResponseEntity<Void> editarSerie(@PathVariable Long idSerie, @RequestBody EditarSerieDTO dto) {
        treinoService.editarSerie(idSerie, dto);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/finalizar/{idSessao}")
    public ResponseEntity<SessaoTreinoResponseDTO> finalizarSessaoTreino(@PathVariable Long idSessao) {
        var response = treinoService.finalizarSessaoTreino(idSessao);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{idSessao}")
    public ResponseEntity<Void> deletarSessao(@PathVariable Long idSessao) {
        treinoService.deletarSessao(idSessao);
        return ResponseEntity.noContent().build();
    }
}
