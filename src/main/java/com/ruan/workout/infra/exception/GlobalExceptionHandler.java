package com.ruan.workout.infra.exception;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({ValidationPesoException.class, ValidationExercicioException.class, ValidationUsuarioException.class, ValidationRotinaException.class})
    public ResponseEntity<ErroRespostaDTO> tratarErroValidacao(RuntimeException e) {
        ErroRespostaDTO erro = new ErroRespostaDTO(HttpStatus.BAD_REQUEST.value(),
                "Regra de Negócio Violada", e.getMessage());
        return ResponseEntity.badRequest().body(erro);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErroRespostaDTO> tratarErro404(EntityNotFoundException e) {
        ErroRespostaDTO erro = new ErroRespostaDTO(HttpStatus.NOT_FOUND.value(),
                "Recurso não encontrado",
                e.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }
}
