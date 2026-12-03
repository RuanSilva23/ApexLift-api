package com.ruan.workout.controller;

import com.ruan.workout.domain.usuario.Usuario;
import com.ruan.workout.domain.usuario.dto.LoginDTO;
import com.ruan.workout.domain.usuario.dto.TokenDTO;
import com.ruan.workout.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {
    private AuthenticationManager authenticationManager;
    private TokenService token;

    public AuthenticationController(AuthenticationManager authenticationManager, TokenService token) {
        this.authenticationManager = authenticationManager;
        this.token = token;
    }

    @PostMapping("/login")
    public ResponseEntity<TokenDTO> login(@RequestBody @Valid LoginDTO dto) {
        var dadosLogin = new UsernamePasswordAuthenticationToken(dto.usuario(), dto.password());
        var auth = authenticationManager.authenticate(dadosLogin);

        Usuario usuarioAutenticado = (Usuario) auth.getPrincipal();
        String tokenJWT = token.gerarToken(usuarioAutenticado);

        String roleName = usuarioAutenticado.getRole() != null
                ? usuarioAutenticado.getRole().name() : "USUARIOALUNO";

        return ResponseEntity.ok(new TokenDTO(
                tokenJWT,
                usuarioAutenticado.getId(),
                usuarioAutenticado.getUsuario(),
                usuarioAutenticado.getName(),
                roleName
                ));
    }
}
