package com.MeusTreinos.aluno;

import com.MeusTreinos.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    @Query("SELECT a From Aluno a WHERE a.usuario.login = ?1")
    Optional<Aluno> findPeloUsuario(String login);


    @Query("SELECT a From Aluno a WHERE a.usuario.login = ?1")
    Optional<Aluno> findByLogin(String login);

    @Query("SELECT a.areaAfetada From Aluno a WHERE a.id = ?1")
    Optional<List<TipoDeDor>> procurarPorListaDeLimitacoes(Long id);

}
