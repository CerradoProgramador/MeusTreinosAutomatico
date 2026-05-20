package com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.dto.novosHistoricos;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record DadosCriacaoNovoHistorico(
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