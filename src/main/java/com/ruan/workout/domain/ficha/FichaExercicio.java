package com.ruan.workout.domain.ficha;

import com.ruan.workout.domain.exercicio.Exercicio;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class FichaExercicio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "rotina_id", nullable = false)
    private Rotina rotina;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exercicio_id", nullable = false)
    private Exercicio exercicio;

    private Integer ordem;
    private Integer seriesAlvo;
    private Integer repeticoesAlvo;
    private Double cargaAlvo;
    private Integer descansoSeg;

    @Column(columnDefinition = "boolean default false", nullable = false)
    private Boolean aquecimento = false;
    @Column(name = "grupo_bi_set")
    private Integer grupoBiSet;

}
