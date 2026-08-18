package com.ruan.workout.domain.sessao.service;

import com.ruan.workout.domain.exercicio.Exercicio;
import com.ruan.workout.domain.exercicio.ExercicioRepository;
import com.ruan.workout.domain.ficha.FichaExercicio;
import com.ruan.workout.domain.ficha.Rotina;
import com.ruan.workout.domain.ficha.RotinaRepository;
import com.ruan.workout.domain.serietreino.SerieTreino;
import com.ruan.workout.domain.serietreino.SerieTreinoRepository;
import com.ruan.workout.domain.serietreino.dto.EditarSerieDTO;
import com.ruan.workout.domain.serietreino.dto.SerieTreinoRequestDTO;
import com.ruan.workout.domain.serietreino.dto.SerieTreinoResponseDTO;
import com.ruan.workout.domain.sessao.SessaoTreino;
import com.ruan.workout.domain.sessao.SessaoTreinoRepository;
import com.ruan.workout.domain.sessao.dto.SessaoTreinoResponseDTO;
import com.ruan.workout.domain.usuario.Usuario;
import com.ruan.workout.domain.usuario.UsuarioRepository;
import com.ruan.workout.infra.exception.ValidationExercicioException;
import com.ruan.workout.infra.exception.ValidationRotinaException;
import com.ruan.workout.infra.exception.ValidationUsuarioException;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class SessaoTreinoService {
    private UsuarioRepository usuarioRepository;

    private SessaoTreinoRepository treinoRepository;

    private ExercicioRepository exercicioRepository;

    private SerieTreinoRepository serieTreinoRepository;

    private RotinaRepository rotinaRepository;

    @Transactional
    public SessaoTreinoResponseDTO iniciarSessaoTreino(Long idUsuario, Long idRotina) {
        Usuario usuario = usuarioExiste(idUsuario);

        SessaoTreino sessao = new SessaoTreino();
        sessao.setUsuario(usuario);
        sessao.setDataHoraInicio(LocalDateTime.now());
        sessao.setStatus("EM_ANDAMENTO");

        Rotina rotina = rotinaExiste(idRotina);

        if (rotina != null) {
            sessao.setRotina(rotina);
        }


        SessaoTreino salva = treinoRepository.save(sessao);
        return converterParaDTO(salva);

    }

    @Transactional
    public SerieTreinoResponseDTO salvaSerie(SerieTreinoRequestDTO dto) {
        SessaoTreino sessao = sessaoExiste(dto.idSessao());
        Exercicio exercicio = exercicioExiste(dto.idExercicio());

        SerieTreino serieTreino = new SerieTreino(sessao, exercicio, dto.carga(), dto.repeticoes());
        serieTreino.setAquecimento(dto.aquecimento() != null && dto.aquecimento());
        serieTreino.setGrupoBiSet(dto.grupoBiSet());

        SerieTreino salva = serieTreinoRepository.save(serieTreino);

        return new SerieTreinoResponseDTO(
                salva.getId(),
                salva.getSessaoTreino().getId(),
                salva.getExercicio().getId(),
                salva.getExercicio().getNome(),
                salva.getCarga(),
                salva.getRepeticoes(),
                salva.getAquecimento(),
                salva.getGrupoBiSet(),
                salva.getDataHoraExecucao()
        );
    }

    @Transactional(readOnly = true)
    public List<SessaoTreinoResponseDTO> historicoSessoes(Long idUsuario) {
        usuarioExiste(idUsuario);

        return treinoRepository.findByUsuarioIdOrderByDataHoraInicioDesc(idUsuario).stream().map(this::converterParaDTO).toList();
    }

    @Transactional(readOnly = true)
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
                        e.getAquecimento(),
                        e.getGrupoBiSet(),
                        e.getDataHoraExecucao())).toList();
    }

    public void editarSerie(Long idSerie, EditarSerieDTO dto) {
        SerieTreino serie = serieTreinoExiste(idSerie);
        serie.setCarga(BigDecimal.valueOf(dto.carga()));
        serie.setRepeticoes(dto.repeticoes());
    }

    @Transactional
    public SessaoTreinoResponseDTO finalizarSessaoTreino(Long idSessao) {
        SessaoTreino sessao = sessaoExiste(idSessao);
        sessao.setDataHoraFim(LocalDateTime.now());
        sessao.setStatus("FINALIZADO");
        SessaoTreino atualizada = treinoRepository.save(sessao);

        return converterParaDTO(atualizada);
    }

    @Transactional
    public void deletarSessao(Long idSessao) {
        SessaoTreino sessao = sessaoExiste(idSessao);
        treinoRepository.delete(sessao);
    }

    // Metodo para validação de usuario e evitar repetição desnecessaria
    private @NonNull Usuario usuarioExiste(Long idUsuario) {
        return usuarioRepository.findById(idUsuario).orElseThrow(() -> new ValidationUsuarioException("Usuario não encontrado ou não cadastrado no sistema!"));
    }

    // Metodo para validação de sessao e evitar repetição desnecessaria
    private @NonNull SessaoTreino sessaoExiste(Long idSessao) {
        return treinoRepository.findById(idSessao).orElseThrow(() -> new ValidationUsuarioException("Sessão não encontrada!"));
    }

    private Rotina rotinaExiste(Long idRotina) {
        if (idRotina == null){
            return null;
        }
        return rotinaRepository.findById(idRotina).orElseThrow(() -> new ValidationRotinaException("Rotina não encontrada ou null!"));
    }

    // Metodo para validação de exercicio e evitar repetição desnecessaria
    private @NonNull Exercicio exercicioExiste(Long idExercicio) {
        return exercicioRepository.findById(idExercicio).orElseThrow(() -> new ValidationExercicioException("Exercicio não encontrado!"));
    }

    private SerieTreino serieTreinoExiste(Long idSerieTreino) {
        return serieTreinoRepository.findById(idSerieTreino).orElseThrow(() -> new ValidationExercicioException("Serie não encontrada!"));
    }

    private SessaoTreinoResponseDTO converterParaDTO(SessaoTreino sessao) {
        String nomeRotina = (sessao.getRotina() != null) ? sessao.getRotina().getNome() : "Treino Livre";

        List<SerieTreinoResponseDTO> seriesDTO = (sessao.getSeries() != null) ? sessao.getSeries().stream()
                .map(s -> new SerieTreinoResponseDTO(
                        s.getId(),
                        s.getSessaoTreino().getId(),
                        s.getExercicio().getId(),
                        s.getExercicio().getNome(),
                        s.getCarga(),
                        s.getRepeticoes(),
                        s.getAquecimento(),
                        s.getGrupoBiSet(),
                        s.getDataHoraExecucao()))
                .toList() : List.of();

        return new SessaoTreinoResponseDTO(
                sessao.getId(),
                sessao.getUsuario().getId(),
                nomeRotina,
                sessao.getDataHoraInicio(),
                sessao.getDataHoraFim(),
                sessao.getStatus(),
                seriesDTO);
    }
}
