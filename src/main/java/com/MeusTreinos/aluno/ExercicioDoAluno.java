package com.MeusTreinos.aluno;

import com.MeusTreinos.Aluno;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity(name = "ExercicioDoAluno")
@Table(name = "exercicios_dos_alunos")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@Getter
@Setter
public class ExercicioDoAluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private int repeticoes;

    private int series;

    @Column(name = "tempo_de_descanso")
    private int tempoDeDescanso;

    private String descricaoTreino;

    private LocalDate dataCriacao;

    private LocalDate dataVencimento;

    @Enumerated(EnumType.STRING)
    private GrupoMuscular grupoMuscular;

    @Enumerated(EnumType.STRING)
    @Column(name = "dia_da_semana")
    private DiaDaSemana diaDaSemana;

    @Enumerated(EnumType.STRING)
    private AgrupamentoDoTreino agrupamentoDoTreino;

    @Column(name = "link_do_video")
    private String linkDoVideo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

}