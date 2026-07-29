package com.ruan.workout.domain.sessao.service;

import com.ruan.workout.domain.exercicio.Exercicio;
import com.ruan.workout.domain.exercicio.ExercicioRepository;
import com.ruan.workout.domain.serietreino.SerieTreino;
import com.ruan.workout.domain.serietreino.SerieTreinoRepository;
import com.ruan.workout.domain.serietreino.dto.SerieTreinoRequestDTO;
import com.ruan.workout.domain.serietreino.dto.SerieTreinoResponseDTO;
import com.ruan.workout.domain.sessao.SessaoTreino;
import com.ruan.workout.domain.sessao.SessaoTreinoRepository;
import com.ruan.workout.domain.sessao.dto.SessaoTreinoResponseDTO;
import com.ruan.workout.domain.usuario.Usuario;
import com.ruan.workout.domain.usuario.UsuarioRepository;
import com.ruan.workout.infra.exception.ValidationExercicioException;
import com.ruan.workout.infra.exception.ValidationUsuarioException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class SessaoTreinoServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private SessaoTreinoRepository sessaoTreinoRepository;

    @Mock
    private ExercicioRepository exercicioRepository;

    @Mock
    private SerieTreinoRepository serieTreinoRepository;

    @InjectMocks
    private SessaoTreinoService sessaoTreinoService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void iniciarSessaoTreino_Success() {
        Long usuarioId = 1L;
        Usuario usuario = new Usuario();
        usuario.setId(usuarioId);
        SessaoTreino sessaoTreino = new SessaoTreino(usuario);

        when(usuarioRepository.findById(usuarioId)).thenReturn(Optional.of(usuario));
        when(sessaoTreinoRepository.save(any(SessaoTreino.class))).thenReturn(sessaoTreino);

        SessaoTreinoResponseDTO response = sessaoTreinoService.iniciarSessaoTreino(usuarioId);

        assertNotNull(response);
        assertEquals(usuarioId, response.idUsuario());
    }

    @Test
    void iniciarSessaoTreino_UsuarioNaoEncontrado() {
        Long usuarioId = 1L;
        when(usuarioRepository.findById(usuarioId)).thenReturn(Optional.empty());

        assertThrows(ValidationUsuarioException.class, () -> sessaoTreinoService.iniciarSessaoTreino(usuarioId));
    }

    @Test
    void salvaSerie_Success() {
        Long sessaoId = 1L;
        Long exercicioId = 1L;
        SerieTreinoRequestDTO requestDTO = new SerieTreinoRequestDTO(sessaoId, exercicioId, BigDecimal.TEN, 10);

        SessaoTreino sessaoTreino = new SessaoTreino();
        sessaoTreino.setId(sessaoId);
        Exercicio exercicio = new Exercicio();
        exercicio.setId(exercicioId);
        exercicio.setNome("Supino");

        when(sessaoTreinoRepository.findById(sessaoId)).thenReturn(Optional.of(sessaoTreino));
        when(exercicioRepository.findById(exercicioId)).thenReturn(Optional.of(exercicio));
        when(serieTreinoRepository.save(any(SerieTreino.class))).thenAnswer(invocation -> invocation.getArgument(0));

        SerieTreinoResponseDTO response = sessaoTreinoService.salvaSerie(requestDTO);

        assertNotNull(response);
        assertEquals(sessaoId, response.idSessao());
        assertEquals(exercicioId, response.idExercicio());
    }

    @Test
    void salvaSerie_SessaoNaoEncontrada() {
        Long sessaoId = 1L;
        SerieTreinoRequestDTO requestDTO = new SerieTreinoRequestDTO(sessaoId, 1L, BigDecimal.TEN, 10);

        when(sessaoTreinoRepository.findById(sessaoId)).thenReturn(Optional.empty());

        assertThrows(ValidationUsuarioException.class, () -> sessaoTreinoService.salvaSerie(requestDTO));
    }

    @Test
    void salvaSerie_ExercicioNaoEncontrado() {
        Long exercicioId = 1L;
        SerieTreinoRequestDTO requestDTO = new SerieTreinoRequestDTO(1L, exercicioId, BigDecimal.TEN, 10);

        when(sessaoTreinoRepository.findById(1L)).thenReturn(Optional.of(new SessaoTreino()));
        when(exercicioRepository.findById(exercicioId)).thenReturn(Optional.empty());

        assertThrows(ValidationExercicioException.class, () -> sessaoTreinoService.salvaSerie(requestDTO));
    }

    @Test
    void finalizarSessaoTreino_Success() {
        Long sessaoId = 1L;
        SessaoTreino sessaoTreino = new SessaoTreino();
        sessaoTreino.setId(sessaoId);
        sessaoTreino.setUsuario(new Usuario());
        sessaoTreino.setDataHoraInicio(LocalDateTime.now().minusHours(1));

        when(sessaoTreinoRepository.findById(sessaoId)).thenReturn(Optional.of(sessaoTreino));
        when(sessaoTreinoRepository.save(any(SessaoTreino.class))).thenAnswer(invocation -> {
            SessaoTreino st = invocation.getArgument(0);
            st.setDataHoraFim(LocalDateTime.now());
            return st;
        });

        SessaoTreinoResponseDTO response = sessaoTreinoService.finalizarSessaoTreino(sessaoId);

        assertNotNull(response);
        assertNotNull(response.dataHoraFim());
    }

    @Test
    void finalizarSessaoTreino_SessaoNaoEncontrada() {
        Long sessaoId = 1L;
        when(sessaoTreinoRepository.findById(sessaoId)).thenReturn(Optional.empty());

        assertThrows(ValidationUsuarioException.class, () -> sessaoTreinoService.finalizarSessaoTreino(sessaoId));
    }
}
