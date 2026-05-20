package com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.service;


import com.MeusTreinos.aluno.AlunoRepository;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.service.dtos.HExercicioModificado;
import com.MeusTreinos.historicoDeExercicios.HistoricoDeExerciciosRepository;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.dto.modificacaoHistoricos.DadosNovaModificacao;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.erros.MensagemErroValidacoes;
import com.MeusTreinos.infra.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class ServicechangeWorkout {


    @Autowired
    private TokenService tokenService;
    @Autowired
    private AlunoRepository alunoRepository;
    @Autowired
    private HistoricoDeExerciciosRepository historicoDoExercicioRepository;

    public List<HExercicioModificado> trocarVariasvezesHistoricodoaluno(String authorization, List<DadosNovaModificacao> lista) {
        var subject = tokenService.getSubject(authorization);
        var aluno = alunoRepository.findByLogin(subject);

        List<HExercicioModificado> resultados = new ArrayList<>();

        for (DadosNovaModificacao dto : lista) {

            var h = historicoDoExercicioRepository
                    .findByDataDeTreinoAndNomeUnico(dto.dataDoCalendario(), aluno.get().getId(), dto.nome().toLowerCase(Locale.ROOT), dto.numeroDaSerie())
                    .orElseThrow(() -> new MensagemErroValidacoes("Registro não encontrado para: " + dto.nome()));


            h.setNumeroDaSerie(dto.numeroDaSerie());
            h.setNumeroDeRepeticoes(dto.numeroDeRepeticoes());
            h.setDataDeModificacao(LocalDate.now());

            historicoDoExercicioRepository.save(h);

            resultados.add(new HExercicioModificado(
                    h.getNome(),
                    h.getDataDeModificacao(),
                    h.getNumeroDaSerie(),
                    h.getNumeroDeRepeticoes(),
                    h.getLinkDoVideo()
            ));
        }

        return resultados;
    }
}

