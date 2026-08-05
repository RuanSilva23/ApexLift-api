package com.ruan.workout.domain.ficha.service;

import com.ruan.workout.domain.exercicio.Exercicio;
import com.ruan.workout.domain.exercicio.ExercicioRepository;
import com.ruan.workout.domain.ficha.FichaExercicio;
import com.ruan.workout.domain.ficha.Rotina;
import com.ruan.workout.domain.ficha.RotinaRepository;
import com.ruan.workout.domain.ficha.dto.CriarFichaRequestDTO;
import com.ruan.workout.domain.ficha.dto.FichaResponseDTO;
import com.ruan.workout.domain.ficha.dto.ItemFichaRequestDTO;
import com.ruan.workout.domain.ficha.dto.RotinaResponseDTO;
import com.ruan.workout.domain.usuario.Usuario;
import com.ruan.workout.domain.usuario.UsuarioRepository;
import com.ruan.workout.infra.exception.ValidationExercicioException;
import com.ruan.workout.infra.exception.ValidationRotinaException;
import com.ruan.workout.infra.exception.ValidationUsuarioException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class FichaService {
    private UsuarioRepository usuarioRepository;

    private ExercicioRepository exercicioRepository;

    private RotinaRepository rotinaRepository;

    @Transactional
    public RotinaResponseDTO montarFicha(CriarFichaRequestDTO dto) {
        Usuario usuario = usuarioExiste(dto.idUsuario());
        Rotina rotina = new Rotina();
        rotina.setUsuario(usuario);
        rotina.setNome(dto.nome());
        rotina.setDescricao(dto.descricao());
        rotina.setExercicios(dto.itemFicha().stream().map(e -> converterItem(e, rotina)).toList());
        Rotina rotinaSalva = rotinaRepository.save(rotina);
        return converterRotinaResponseDTO(rotinaSalva);
    }

    @Transactional(readOnly = true)
    public List<RotinaResponseDTO> listarPorUsuario(Long idUsuario) {
        Usuario usuario = usuarioExiste(idUsuario);
        List<Rotina> rotinas = rotinaRepository.findAllByUsuario(usuario);
        return rotinas.stream().map(this::converterRotinaResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public RotinaResponseDTO buscarPorId(Long idRotina) {
        Rotina rotina = rotinaExiste(idRotina);
        return converterRotinaResponseDTO(rotina);
    }

    // Métodos para validação de entidades
    private Usuario usuarioExiste(Long idUsuario) {
        return usuarioRepository.findById(idUsuario).orElseThrow(() -> new ValidationUsuarioException("Usuario não encontrado"));
    }

    private Exercicio exercicioExiste(Long idExercicio) {
        return exercicioRepository.findById(idExercicio).orElseThrow(() -> new ValidationExercicioException("Exercicio não encontrado"));
    }

    private Rotina rotinaExiste(Long idRotina) {
        return rotinaRepository.findById(idRotina).orElseThrow(() -> new ValidationRotinaException("Rotina não encontrada"));
    }

    // Métodos para conversão de DTOs
    private FichaExercicio converterItem(ItemFichaRequestDTO itemDto, Rotina rotina) {
        Exercicio exercicio = exercicioExiste(itemDto.idExercicio());
        FichaExercicio fichaExercicio = new FichaExercicio();
        fichaExercicio.setRotina(rotina);
        fichaExercicio.setExercicio(exercicio);
        fichaExercicio.setOrdem(itemDto.ordem());
        fichaExercicio.setCargaAlvo(itemDto.cargaAlvo());
        fichaExercicio.setRepeticoesAlvo(itemDto.repeticoesAlvo());
        fichaExercicio.setSeriesAlvo(itemDto.seriesAlvo());
        fichaExercicio.setDescansoSeg(itemDto.descanso());
        return fichaExercicio;
    }

    private FichaResponseDTO converterItemResponseDTO(FichaExercicio item) {
        return new FichaResponseDTO(
                item.getId(),
                item.getExercicio().getId(),
                item.getExercicio().getNome(),
                item.getOrdem(),
                item.getSeriesAlvo(),
                item.getRepeticoesAlvo(),
                item.getCargaAlvo(),
                item.getDescansoSeg(),
                item.getExercicio().getGrupoMuscular()
        );
    }

    private RotinaResponseDTO converterRotinaResponseDTO(Rotina rotina) {
        return new RotinaResponseDTO(
                rotina.getId(),
                rotina.getNome(),
                rotina.getDescricao(),
                rotina.getExercicios().stream().map(this::converterItemResponseDTO).toList()
        );
    }
}
