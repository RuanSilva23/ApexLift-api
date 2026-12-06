package com.ruan.workout.domain.sessao;

import com.ruan.workout.domain.ficha.Rotina;
import com.ruan.workout.domain.serietreino.SerieTreino;
import com.ruan.workout.domain.usuario.Usuario;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
@Entity
public class SessaoTreino {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rotina_id")
    private Rotina rotina;
    private LocalDateTime dataHoraInicio;
    private LocalDateTime dataHoraFim;
    private String status;
    @OneToMany(mappedBy = "sessaoTreino", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SerieTreino> series = new ArrayList<>();


    public SessaoTreino() {}

    public SessaoTreino(Usuario usuario) {
        this.usuario = usuario;
        this.dataHoraInicio = LocalDateTime.now();
    }
}
