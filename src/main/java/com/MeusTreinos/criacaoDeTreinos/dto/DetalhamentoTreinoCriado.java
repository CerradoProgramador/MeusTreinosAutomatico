package com.MeusTreinos.criacaoDeTreinos.dto;

import com.MeusTreinos.aluno.DiaDaSemana;
import com.MeusTreinos.aluno.ExercicioDoAluno;
import com.MeusTreinos.aluno.GrupoMuscular;


public record DetalhamentoTreinoCriado(
        String nomeExercicio,
        GrupoMuscular grupoMuscular,
        DiaDaSemana diaDaSemana,
        String linkDoVideo,
        String DescricaoDoTreino
) {
    public DetalhamentoTreinoCriado(ExercicioDoAluno e){
        this(e.getNome(), e.getGrupoMuscular(), e.getDiaDaSemana(), e.getLinkDoVideo(), e.getDescricaoTreino());
    }
}
