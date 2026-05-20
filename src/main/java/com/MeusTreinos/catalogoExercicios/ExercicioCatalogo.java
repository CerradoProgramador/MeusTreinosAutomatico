package com.MeusTreinos.catalogoExercicios;

import com.MeusTreinos.aluno.GrupoMuscular;
import jakarta.persistence.*;
import lombok.*;

@Entity(name = "ExercicioCatalogo")
@Table(name = "catalogo_de_exercicios")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@Getter
@Setter
public class ExercicioCatalogo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String nome;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column(name = "grupo_muscular", nullable = false, length = 50)
    private GrupoMuscular grupoMuscular;


    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Dificuldade dificuldade;

    @Column(name = "link_do_video")
    private String linkVideoExecucao;

}