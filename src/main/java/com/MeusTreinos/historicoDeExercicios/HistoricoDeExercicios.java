package com.MeusTreinos.historicoDeExercicios;

import com.MeusTreinos.Aluno;
import com.MeusTreinos.aluno.AgrupamentoDoTreino;
import com.MeusTreinos.aluno.DiaDaSemana;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;

//TODO CRIAR DOC.FLYWAY

@Entity(name = "HistoricoDeExercicios")
@Table(name = "historico_de_exercicios")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class HistoricoDeExercicios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String nome;
    @ManyToOne
    private Aluno aluno;
    @Column(name = "series")
    private Integer numeroDaSerie;
    @Column(name = "repeticoes")
    private Integer numeroDeRepeticoes;
    @Column(name = "duracao")
    private Integer tempoDeDescanso;
    @Column(name = "descricao_de_treino")
    private String descricaoDeTreino;
    //Todo treino tem um dia marcado (DiaDaSemana) - Para que não ocorra erros de ENTIDADES referenciarem dados erronios do BD - {
    // Regras de Negocio (
    // * -> Na Hora da criação de um HISTORICO - o Frond End vai passar o valor de LocalDate;
    // )
    @Column(name = "data_do_treino")
    private LocalDate dataDoTreino;
    @Column(name = "data_de_modificacao")
    private LocalDate dataDeModificacao;
    @Enumerated(EnumType.STRING)
    private AgrupamentoDoTreino agrupamentoDoTreino;
    private String linkDoVideo;


    public HistoricoDeExercicios(String nome, Aluno aluno, Integer numeroDaSerie, Integer numeroDeRepeticoes, Integer tempoDeDescanso, LocalDate dataDeTreino, LocalDate dataDeModificacao, String linkDoVideo) {
        this.nome = nome;
        this.aluno = aluno;
        this.numeroDaSerie = numeroDaSerie;
        this.numeroDeRepeticoes = numeroDeRepeticoes;
        this.tempoDeDescanso = tempoDeDescanso;
        this.dataDoTreino = dataDeTreino;
        this.dataDeModificacao = dataDeModificacao;
        this.linkDoVideo = linkDoVideo;
    }

}
