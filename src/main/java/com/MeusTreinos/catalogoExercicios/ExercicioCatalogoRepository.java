package com.MeusTreinos.catalogoExercicios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;


public interface ExercicioCatalogoRepository extends JpaRepository<ExercicioCatalogo, Long> {


    @Query("SELECT e FROM ExercicioDoAluno e WHERE e.aluno.id = ?1")
    Optional<ExercicioCatalogo> findByAlunoId(Long alunoId);
}
