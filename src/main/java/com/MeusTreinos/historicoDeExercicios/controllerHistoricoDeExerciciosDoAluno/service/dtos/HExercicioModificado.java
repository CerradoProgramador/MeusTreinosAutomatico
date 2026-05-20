package com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.service.dtos;

import java.time.LocalDate;

public record HExercicioModificado(
        String nome,
        LocalDate data_do_treino,
        Integer numero_da_serie,
        Integer numero_de_repeticoes,
        String link_do_video
) {
}

