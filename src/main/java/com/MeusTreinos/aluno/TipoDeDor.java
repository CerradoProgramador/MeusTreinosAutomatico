package com.MeusTreinos.aluno;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TipoDeDor {

    @JsonAlias("area_afetada")
    @Enumerated(EnumType.STRING)
    private AreaAfetada areaAfetada;
    @JsonAlias("nivel_dor")
    @Min(1)
    @Max(5)
    private Integer nivelDor;
    @JsonAlias("descricao_da_dor")
    private String descricaoDaDor;
}
