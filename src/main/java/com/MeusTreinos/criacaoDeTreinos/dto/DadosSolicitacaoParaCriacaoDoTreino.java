package com.MeusTreinos.criacaoDeTreinos.dto;

import com.MeusTreinos.catalogoExercicios.Dificuldade;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record DadosSolicitacaoParaCriacaoDoTreino(
        Dificuldade dificuldade,
        @Min(1)
        @Max(5)
        Integer diasDisponiveis
) {
}