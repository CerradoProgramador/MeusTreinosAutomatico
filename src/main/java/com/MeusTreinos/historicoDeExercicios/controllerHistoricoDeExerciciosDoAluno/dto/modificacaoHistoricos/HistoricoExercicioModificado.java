package com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.dto.modificacaoHistoricos;

import com.MeusTreinos.historicoDeExercicios.HistoricoDeExercicios;

public record HistoricoExercicioModificado(
        String nome,
        Integer numeroDaSerie,
        Integer numeroDeRepeticoes,
        String linkDoVideo
) {

    public HistoricoExercicioModificado(HistoricoDeExercicios h) {
        this(h.getNome(),h.getNumeroDaSerie(), h.getNumeroDeRepeticoes(), h.getLinkDoVideo());
    }

}
