package com.MeusTreinos.aluno;

import java.time.DayOfWeek;

public enum DiaDaSemana {
    SEGUNDA("SEGUNDA", "MONDAY"),
    TERCA("TERCA", "TUESDAY"),
    QUARTA("QUARTA", "WEDNESDAY"),
    QUINTA("QUINTA", "THURSDAY"),
    SEXTA("SEXTA", "FRIDAY"),
    SABADO("SABADO", "SATURDAY"),
    DOMINGO("DOMINGO", "SUNDAY");

    private String emPortugues;
    private String emIngles;

    DiaDaSemana(String emPortugues, String emIngles) {
        this.emPortugues = emPortugues;
        this.emIngles = emIngles;
    }

    public static String getEmPortugues(DayOfWeek diaDaSemanaEmIngles) {

        var emString = diaDaSemanaEmIngles.toString();

        for (DiaDaSemana e : DiaDaSemana.values()) {
            if (emString.equals(e.emIngles)){
                return e.emPortugues;
            }
        }
        return null;
    }

    public static DayOfWeek getDayOfTheWeek(DiaDaSemana diaDaSemanaEmPT) {

        String emString = diaDaSemanaEmPT.emPortugues;

        for (DiaDaSemana e : DiaDaSemana.values()) {
            if (emString.equals(e.emPortugues)){
                for (DayOfWeek day : DayOfWeek.values()) {
                    if (e.emIngles.equals(day.toString())){
                        return day;
                    }
                }
            }
        }
        return null;
    }
}
