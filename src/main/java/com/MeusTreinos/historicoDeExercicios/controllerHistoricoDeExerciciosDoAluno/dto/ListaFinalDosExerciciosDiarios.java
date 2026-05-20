package com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.dto;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.service.dtos.DetalhesExercicioDTO;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.dto.modificacaoHistoricos.HistoricoExercicioModificado;

import java.util.List;

public record ListaFinalDosExerciciosDiarios(
        List<DetalhesExercicioDTO> exerciciosNaoModificados,
        List<HistoricoExercicioModificado> exerciciosModificados

) {
}
