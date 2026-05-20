package com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.service;


import com.MeusTreinos.Aluno;
import com.MeusTreinos.aluno.AlunoRepository;
import com.MeusTreinos.aluno.DiaDaSemana;
import com.MeusTreinos.aluno.ExercicioDoAluno;
import com.MeusTreinos.aluno.exerciciosDoAluno.ExercicioDoAlunoRepository;
import com.MeusTreinos.historicoDeExercicios.HistoricoDeExercicios;
import com.MeusTreinos.historicoDeExercicios.HistoricoDeExerciciosRepository;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.dto.novosHistoricos.DadosCriacaoNovoHistorico;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.dto.novosHistoricos.HistoricoDeExercicioCriado;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.erros.MensagemErroValidacoes;
import com.MeusTreinos.infra.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class ServiceAtualizacaoDoExercicio {

    @Autowired
    private TokenService tokenService;
    @Autowired
    private AlunoRepository alunoRepository;
    @Autowired
    private HistoricoDeExerciciosRepository historicoDoExercicioRepository;
    @Autowired
    private ExercicioDoAlunoRepository exercicioDoAlunoRepository;

    public List<HistoricoDeExercicioCriado> colocarHistoricodoExercicio(String tokenJwt, List<DadosCriacaoNovoHistorico> atualizacao) {
        var subject = tokenService.getSubject(tokenJwt);
        var aluno = alunoRepository.findByLogin(subject)
                .orElseThrow(() -> new MensagemErroValidacoes("O Usuario não foi encontrado"));

        List<HistoricoDeExercicioCriado> exercicioCreatedList = new ArrayList<>();

        for (var detalhe : atualizacao) {

            var exercicioDoAluno = verificarSeExerciciosExistem(detalhe.nome(), aluno.getId());
            HistoricoDeExercicios historicoDoExercicio = getHistoricoDoExercicio(exercicioDoAluno, detalhe, aluno);
            historicoDoExercicioRepository.save(historicoDoExercicio);
            var exercicioCreated = getHExercicioCreated(historicoDoExercicio);
            exercicioCreatedList.add(exercicioCreated);


        }


        return exercicioCreatedList;
    }

    private ExercicioDoAluno verificarSeExerciciosExistem(String nomeDoTreino, Long id) {
        return exercicioDoAlunoRepository.procurarUnicoNome(nomeDoTreino, id).orElseThrow(() -> new MensagemErroValidacoes("OBJETO NÃO EXISTE"));
    }

    private HistoricoDeExercicios getHistoricoDoExercicio(ExercicioDoAluno exercicioDoAluno, DadosCriacaoNovoHistorico detalhe, Aluno alunoObj) {
        var nome = exercicioDoAluno.getNome();
        var dataDoCalendario = detalhe.dataDoCalendario();
        var numeroDaSerie = detalhe.numeroDaSerie();
        var numeroDeRepeticoes = detalhe.numeroDeRepeticoes();
        retornaSeExercicioedaquelaData(nome, dataDoCalendario, alunoObj.getId());
        var diaDoCalendario = dataDoCalendario.getDayOfWeek();
        var diaDoTreinoEmDayOfWeek = DiaDaSemana.getDayOfTheWeek(exercicioDoAluno.getDiaDaSemana());
        if (diaDoCalendario != diaDoTreinoEmDayOfWeek) {
            throw new MensagemErroValidacoes("ESTE TREINO NÃO É DESTE DIA DA SEMANA!! ");
        }
        return new HistoricoDeExercicios(
                exercicioDoAluno.getNome(), alunoObj, numeroDaSerie, numeroDeRepeticoes,
                60, dataDoCalendario, dataDoCalendario, exercicioDoAluno.getLinkDoVideo()
        );
    }

    private void retornaSeExercicioedaquelaData(String nome, LocalDate dataDeTreino, Long id) {
        var treino = exercicioDoAlunoRepository.procurarPorExercicioQueExistaAntesDoExercicioEnviado(nome.toLowerCase(Locale.ROOT), dataDeTreino, id)
                .orElseThrow(() -> new MensagemErroValidacoes("Treino que Aluno enviou não havia sido criado ainda!"));

    }

    private HistoricoDeExercicioCriado getHExercicioCreated(HistoricoDeExercicios historicoDoExercicio) {
        return new HistoricoDeExercicioCriado(historicoDoExercicio);
    }


}

