package com.MeusTreinos.aluno.dto;

import com.MeusTreinos.aluno.TipoDeDor;
import com.fasterxml.jackson.annotation.JsonAlias;

import java.util.List;

public record DadosCadastroAluno(
    double peso,
    double altura,
    @JsonAlias("descricao_de_perfil")
    String descricaoDePerfil,
    @JsonAlias("tipo_de_dor")
    List<TipoDeDor> tipoDeDor
) {
}
