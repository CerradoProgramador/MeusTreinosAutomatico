package com.MeusTreinos.aluno;

public enum AreaAfetada {
    DOR_JOELHO("Joelho"),
    DOR_NAS_PERNAS("Pernas"),
    DOR_OMBRO("Ombro"),
    DOR_LOMBAR("Core/Costas"),
    DOR_PUNHO("Punho"),
    DOR_NOS_BRACOS("Bracos"),
    SEM_LIMITACOES("Nenhuma");

    private final String areaAfetada;

    AreaAfetada(String areaAfetada) {
        this.areaAfetada = areaAfetada;
    }

    public String getAreaAfetada() {
        return areaAfetada;
    }
}
