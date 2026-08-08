package com.ruan.workout.controller;

import com.ruan.workout.domain.usuario.dto.UsuarioDTO;
import com.ruan.workout.domain.usuario.service.UsuarioService;
import com.ruan.workout.infra.exception.ValidationUsuarioException;
import jakarta.validation.ValidationException;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    private UsuarioService usuarioService;


    @PostMapping("/cadastrar")
    public ResponseEntity<String> cadastrarUsuario(@RequestBody UsuarioDTO dto){
        usuarioService.cadastro(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/atualizarsenha/{id}")
    public ResponseEntity<String> atualizarSenha(@PathVariable Long id, @RequestParam String senhaAtual, @RequestBody String novaSenha) {
        usuarioService.atualizarSenha(id, senhaAtual, novaSenha);
        return  ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<String> deletaUsuario(@PathVariable Long id) {
        usuarioService.deletaUsuario(id);
        return ResponseEntity.status(HttpStatus.OK).build();

    }


}
