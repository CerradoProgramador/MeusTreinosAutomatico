package com.MeusTreinos.aluno.exerciciosDoAluno;

import com.MeusTreinos.Aluno;
import com.MeusTreinos.aluno.DiaDaSemana;
import com.MeusTreinos.aluno.ExercicioDoAluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ExercicioDoAlunoRepository extends JpaRepository<ExercicioDoAluno, Long> {


    @Query("SELECT e FROM ExercicioDoAluno e WHERE e.aluno.id = ?1 AND e.diaDaSemana = ?2 AND LOWER(e.nome) NOT IN :nomeDosTreinos")
    List<ExercicioDoAluno> procurarPorExerciciosDoAlunoPeloDiaDaSemanaAtualNAOMODIFICADOS(Long alunoId, DiaDaSemana diaDaSemana, List<String> nomeDosTreinos);


    @Query("SELECT e FROM ExercicioDoAluno e WHERE e.aluno = ?1 AND e.diaDaSemana = ?2")
    List<ExercicioDoAluno> procurarPorExerciciosDoAlunoPeloDiaDaSemanaAtual(Aluno aluno, DiaDaSemana diaDaSemana);

    @Query("SELECT e From ExercicioDoAluno e WHERE e.nome = ?1 AND e.aluno.id = ?2")
    Optional<ExercicioDoAluno> procurarUnicoNome(String nome, Long id);

    @Query("SELECT e from ExercicioDoAluno e WHERE LOWER(e.nome) = ?1 AND e.dataCriacao <= ?2 AND e.aluno.id = ?3")
    Optional<ExercicioDoAluno> procurarPorExercicioQueExistaAntesDoExercicioEnviado(String nome, LocalDate data, Long id);
}
