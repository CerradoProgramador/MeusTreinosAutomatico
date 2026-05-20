package com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.dto.modificacaoHistoricos;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record DadosNovaModificacao(
        @NotBlank
        String nome,
        @NotNull
        LocalDate dataDoCalendario,
        @NotNull
        @Positive
        Integer numeroDaSerie,
        @NotNull
        @Positive
        Integer numeroDeRepeticoes
) {
}
