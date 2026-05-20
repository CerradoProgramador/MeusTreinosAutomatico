package com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.service.dtos;

import com.MeusTreinos.aluno.DiaDaSemana;
import com.MeusTreinos.aluno.ExercicioDoAluno;
import com.MeusTreinos.aluno.GrupoMuscular;
import jakarta.validation.constraints.NotBlank;

public record DetalhesExercicioDTO(
        @NotBlank
        String nome,
        @NotBlank
        DiaDaSemana dataDeTreino,
        @NotBlank
        GrupoMuscular grupoMuscular,
        @NotBlank
        String linkDoVideo
) {
        public DetalhesExercicioDTO(ExercicioDoAluno e){
                this(e.getNome(), e.getDiaDaSemana(), e.getGrupoMuscular(), e.getLinkDoVideo());
        }
}
