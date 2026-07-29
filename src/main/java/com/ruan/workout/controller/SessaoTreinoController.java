package com.ruan.workout.controller;

import com.ruan.workout.domain.serietreino.dto.SerieTreinoRequestDTO;
import com.ruan.workout.domain.serietreino.dto.SerieTreinoResponseDTO;
import com.ruan.workout.domain.sessao.dto.SessaoTreinoResponseDTO;
import com.ruan.workout.domain.sessao.service.SessaoTreinoService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/treinos")
@AllArgsConstructor
public class SessaoTreinoController {
    private SessaoTreinoService treinoService;

    @PostMapping("/iniciar/{idUsuario}")
    public ResponseEntity<SessaoTreinoResponseDTO> iniciarSessaoTreino(@PathVariable Long idUsuario) {
        var response = treinoService.iniciarSessaoTreino(idUsuario);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/finalizar/{idSessao}")
    public ResponseEntity<SessaoTreinoResponseDTO> finalizarSessaoTreino(@PathVariable Long idSessao) {
        var response = treinoService.finalizarSessaoTreino(idSessao);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/salvar-serie")
    public ResponseEntity<SerieTreinoResponseDTO> salvarSerie(@RequestBody SerieTreinoRequestDTO dto){
        var response = treinoService.salvaSerie(dto);
        return ResponseEntity.ok(response);
    }

}
