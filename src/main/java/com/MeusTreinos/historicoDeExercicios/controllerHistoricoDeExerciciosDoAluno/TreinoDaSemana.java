package com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno;

import com.MeusTreinos.aluno.DiaDaSemana;
import com.MeusTreinos.aluno.ExercicioDoAluno;

public record TreinoDaSemana(
        DiaDaSemana diaDaSemana
) {
    public TreinoDaSemana(ExercicioDoAluno e){
        this(e.getDiaDaSemana());
    }

}
