package com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.dto.novosHistoricos;

import com.MeusTreinos.historicoDeExercicios.HistoricoDeExercicios;

import java.time.LocalDate;

public record HistoricoDeExercicioCriado(
        String nome,
        Integer numeroDaSerie,
        Integer numeroDeRepeticoes,
        Integer tempoDeDescanso,
        LocalDate dataDoExercicio
) {

    public HistoricoDeExercicioCriado(HistoricoDeExercicios h) {
        this(
                h.getNome(),
                h.getNumeroDaSerie(),
                h.getNumeroDeRepeticoes(),
                h.getTempoDeDescanso(),
                h.getDataDeModificacao()
        );
    }
}