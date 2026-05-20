package com.MeusTreinos.catalogoExercicios;

import lombok.Getter;

@Getter
public enum Dificuldade {
    INICIANTE("Iniciante"),
    INTERMEDIARIO("Intermediario"),
    AVANCADO("Avancado");

    private final String dificuldade;

    Dificuldade(String dificuldade) {
        this.dificuldade = dificuldade;
    }
}
