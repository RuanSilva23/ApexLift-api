package com.ruan.workout.domain.exercicio;

import com.ruan.workout.domain.exercicio.enums.GrupoMuscular;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "exercicio_ativacao_muscular")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExercicioAtivacaoMuscular {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exercicio_id", nullable = false)
    private Exercicio exercicio;

    @Enumerated(EnumType.STRING)
    @Column(name = "grupo_muscular", nullable = false)
    private GrupoMuscular grupoMuscular;

    @Column(name = "percentual_ativacao", nullable = false)
    private Double percentualAtivacao;
}
