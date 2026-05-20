package com.MeusTreinos;


import com.MeusTreinos.aluno.ExercicioDoAluno;
import com.MeusTreinos.aluno.TipoDeDor;
import com.MeusTreinos.usuario.Usuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Set;

@Entity(name = "Aluno")
@Table(name = "alunos")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double peso;
    private double altura;
    private String descricaoPerfil;

    @ElementCollection
    @CollectionTable(name = "aluno_dores", joinColumns = @JoinColumn(name = "aluno_id"))
    private List<TipoDeDor> areaAfetada;

    @OneToMany(mappedBy = "aluno", cascade = CascadeType.ALL)
    private List<ExercicioDoAluno> treinosDoAluno;

    @OneToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    public Aluno(Double peso, Double altura, String descricaoPerfil, List<TipoDeDor> areaAfetada, Usuario usuario) {
        this.peso = peso;
        this.altura = altura;
        this.descricaoPerfil = descricaoPerfil;
        this.areaAfetada = areaAfetada;
        this.usuario = usuario;
    }
}