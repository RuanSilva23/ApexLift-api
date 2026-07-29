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
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class SessaoTreinoService {
    private UsuarioRepository usuarioRepository;

    private SessaoTreinoRepository treinoRepository;

    private ExercicioRepository exercicioRepository;

    private SerieTreinoRepository serieTreinoRepository;

    public SessaoTreinoResponseDTO iniciarSessaoTreino(Long idUsuario) {
        Usuario usuario = usuarioExiste(idUsuario);

        SessaoTreino sessao = treinoRepository.save(new SessaoTreino(usuario));

        return new SessaoTreinoResponseDTO(
                sessao.getId(),
                sessao.getUsuario().getId(),
                sessao.getDataHoraInicio(),
                sessao.getDataHoraFim()
        );

    }

    public SerieTreinoResponseDTO salvaSerie(SerieTreinoRequestDTO dto) {
        SessaoTreino sessao = sessaoExiste(dto.idSessao());
        Exercicio exercicio = exercicioExiste(dto.idExercicio());

        SerieTreino serieTreino = new SerieTreino(sessao, exercicio, dto.carga(), dto.repeticoes());

        SerieTreino salva = serieTreinoRepository.save(serieTreino);

        return new SerieTreinoResponseDTO(
                salva.getId(),
                salva.getSessaoTreino().getId(),
                salva.getExercicio().getId(),
                salva.getExercicio().getNome(),
                salva.getCarga(),
                salva.getRepeticoes(),
                salva.getDataHoraExecucao()
        );
    }

    public List<SessaoTreinoResponseDTO> historicoSessoes(Long idUsuario) {
        usuarioExiste(idUsuario);

        return treinoRepository.findByUsuarioIdOrderByDataHoraInicioDesc(idUsuario).stream().map(s -> new SessaoTreinoResponseDTO(s.getId(),
                s.getUsuario().getId(),
                s.getDataHoraInicio(),
                s.getDataHoraFim())).toList();
    }

    public List<SerieTreinoResponseDTO> historicoSeries(Long idUsuario, Long idExercicio) {
        usuarioExiste(idUsuario);
        exercicioExiste(idExercicio);

        return serieTreinoRepository.findBySessaoTreinoUsuarioIdAndExercicioIdOrderByDataHoraExecucaoDesc(idUsuario, idExercicio).stream().map(e ->
                new SerieTreinoResponseDTO(e.getId(),
                        e.getSessaoTreino().getId(),
                        e.getExercicio().getId(),
                        e.getExercicio().getNome(),
                        e.getCarga(),
                        e.getRepeticoes(),
                        e.getDataHoraExecucao())).toList();
    }

    public SessaoTreinoResponseDTO finalizarSessaoTreino(Long idSessao) {
        SessaoTreino sessao = sessaoExiste(idSessao);
        sessao.setDataHoraFim(LocalDateTime.now());
        SessaoTreino atualizada = treinoRepository.save(sessao);

        return new SessaoTreinoResponseDTO(atualizada.getId(),
                atualizada.getUsuario().getId(),
                atualizada.getDataHoraInicio(),
                atualizada.getDataHoraFim());
    }

    // Metodo para validação de usuario e evitar repetição desnecessaria
    private @NonNull Usuario usuarioExiste(Long idUsuario) {
        return usuarioRepository.findById(idUsuario).orElseThrow(() -> new ValidationUsuarioException("Usuario não encontrado ou não cadastrado no sistema!"));
    }

    // Metodo para validação de sessao e evitar repetição desnecessaria
    private @NonNull SessaoTreino sessaoExiste(Long idSessao) {
        return treinoRepository.findById(idSessao).orElseThrow(() -> new ValidationUsuarioException("Sessão não encontrada!"));
    }

    // Metodo para validação de exercicio e evitar repetição desnecessaria
    private @NonNull Exercicio exercicioExiste(Long idExercicio) {
        return exercicioRepository.findById(idExercicio).orElseThrow(() -> new ValidationExercicioException("Exercicio não encontrado!"));
    }
}
