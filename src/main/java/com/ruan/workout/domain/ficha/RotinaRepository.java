package com.ruan.workout.domain.ficha;

import com.ruan.workout.domain.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RotinaRepository extends JpaRepository<Rotina, Long> {
    List<Rotina> findAllByUsuarioAndAtivoTrue(Usuario usuario);

}
