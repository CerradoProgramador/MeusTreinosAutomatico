package com.MeusTreinos.aluno.dto;

import com.MeusTreinos.Aluno;
import com.MeusTreinos.aluno.TipoDeDor;

import java.util.List;

public record DadosDetalhamentoAluno(
        double peso,
        double altura,
        String descricaoDePerfil,
        List<TipoDeDor> tipoDeDor
) {
    public DadosDetalhamentoAluno(Aluno a) {
        this(a.getPeso(), a.getAltura(), a.getDescricaoPerfil(), a.getAreaAfetada());
    }
}
