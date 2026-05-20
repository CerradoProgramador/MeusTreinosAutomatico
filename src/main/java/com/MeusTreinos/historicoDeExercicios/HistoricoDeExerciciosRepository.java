package com.MeusTreinos.historicoDeExercicios;

import com.MeusTreinos.aluno.DiaDaSemana;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface HistoricoDeExerciciosRepository extends JpaRepository<HistoricoDeExercicios, Long> {


    @Query("SELECT h From HistoricoDeExercicios h WHERE h.dataDoTreino = ?1 AND h.aluno.id = ?2 AND h.nome = ?3")
    Optional<List<HistoricoDeExercicios>> findByDataDeTreinoAndNome(LocalDate data, Long id, String nome);


    @Query("SELECT h From HistoricoDeExercicios h WHERE h.dataDoTreino = ?1 AND h.aluno.id = ?2 AND h.nome = ?3 AND h.numeroDaSerie = ?4")
    Optional<HistoricoDeExercicios> findByDataDeTreinoAndNomeUnico(LocalDate data, Long id, String nome, Integer numeroDaSerie);

    @Query("SELECT h From HistoricoDeExercicios h WHERE h.dataDoTreino = ?1 AND h.aluno.id = ?2")
    Optional<List<HistoricoDeExercicios>> findByHistoricoDoDia(LocalDate data, Long id);




}
