package com.ruan.workout.controller;

import com.ruan.workout.domain.historico.dto.PesoRequestDTO;
import com.ruan.workout.domain.historico.dto.PesoResponseDTO;
import com.ruan.workout.domain.historico.service.HistoricoPesoService;
import com.ruan.workout.domain.usuario.dto.PesoMetaRequestDTO;
import com.ruan.workout.domain.usuario.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@AllArgsConstructor
@RequestMapping ("/api/usuario/historicopeso")
public class HistoricoPesoController {
    private HistoricoPesoService historicoPesoService;
    private UsuarioService usuarioService;


    @PostMapping("/cadastro/{id}")
    public ResponseEntity<Map<String, String>> cadastroPeso(@RequestBody PesoRequestDTO dto, @PathVariable Long id) {
        historicoPesoService.cadastrarPeso(dto, id);
        return ResponseEntity.ok(Map.of("mensagem", "Peso cadastrado com sucesso!"));
    }

    @PutMapping("/atualizapeso/{idHistorico}/usuario/{idUsuario}")
    public ResponseEntity<String> atualizaPeso(@RequestBody BigDecimal peso, @PathVariable Long idHistorico, @PathVariable Long idUsuario) {
        historicoPesoService.alterarPeso(idHistorico, idUsuario, peso);
        return ResponseEntity.ok().build();

    }

    @PatchMapping("/pesometa/{idUsuario}")
    public ResponseEntity<Void> atualizaPesoMeta(@RequestBody @Valid PesoMetaRequestDTO dto, @PathVariable Long idUsuario) {
        usuarioService.atualizarPesoMeta(dto.pesoMeta(), idUsuario);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/pesoatual/{idUsuario}")
    public ResponseEntity<PesoResponseDTO> ultimoPesoRegistrado(@PathVariable Long idUsuario) {
        var pesoAtual = historicoPesoService.mostraUltimoPeso(idUsuario);
        return ResponseEntity.ok(pesoAtual);

    }

    @GetMapping("/pesometa/{idUsuario}")
    public ResponseEntity<Map<String, BigDecimal>> pesoMeta(@PathVariable Long idUsuario) {
        BigDecimal meta = usuarioService.consultaPesoMeta(idUsuario);
        return ResponseEntity.ok(Map.of("pesoMeta", meta != null ? meta : BigDecimal.ZERO));
    }

    @GetMapping("/historicopeso/{idUsuario}")
    public ResponseEntity<List<PesoResponseDTO>> historicoPeso(@PathVariable Long idUsuario) {
        var listhistorico = historicoPesoService.historicoPorUsuario(idUsuario);
        return ResponseEntity.ok(listhistorico);

    }
}
