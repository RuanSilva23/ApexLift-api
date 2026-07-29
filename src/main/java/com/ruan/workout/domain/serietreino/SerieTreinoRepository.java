package com.ruan.workout.domain.serietreino;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SerieTreinoRepository extends JpaRepository<SerieTreino, Long> {
    List<SerieTreino> findBySessaoTreinoUsuarioIdAndExercicioIdOrderByDataHoraExecucaoDesc(Long idUsuario, Long idExercicio);
}
