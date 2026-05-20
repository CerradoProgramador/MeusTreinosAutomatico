package com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.service;

import com.MeusTreinos.Aluno;
import com.MeusTreinos.aluno.AlunoRepository;
import com.MeusTreinos.aluno.DiaDaSemana;
import com.MeusTreinos.aluno.ExercicioDoAluno;
import com.MeusTreinos.aluno.exerciciosDoAluno.ExercicioDoAlunoRepository;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.service.dtos.DetalhesExercicioDTO;
import com.MeusTreinos.historicoDeExercicios.HistoricoDeExercicios;
import com.MeusTreinos.historicoDeExercicios.HistoricoDeExerciciosRepository;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.TreinoDaSemana;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.dto.ListaFinalDosExerciciosDiarios;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.dto.modificacaoHistoricos.HistoricoExercicioModificado;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.erros.MensagemErroValidacoes;
import com.MeusTreinos.infra.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

@Service
public class ServiceListaDosTreinos {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private ExercicioDoAlunoRepository exercicioDoAlunoRepository;
    @Autowired
    private HistoricoDeExerciciosRepository historicoDoExercicioRepository;
    @Autowired
    private AlunoRepository alunoRepository;

    public ListaFinalDosExerciciosDiarios retornarLista(String tokenJwt, LocalDate data) {
        var login = tokenService.getSubject(tokenJwt);
        var aluno = getAlunoOrElseThrow(login, alunoRepository);
        var idAluno = aluno.getId();

        var treinoJaAlteradosOptional = historicoDoExercicioRepository.findByHistoricoDoDia(data, idAluno);

        DayOfWeek diaEm = data.getDayOfWeek();
        var dia = DiaDaSemana.getEmPortugues(diaEm);

        List<DetalhesExercicioDTO> listaFinalDeTreinosNaoAlterados;

        if (treinoJaAlteradosOptional.isPresent() && !treinoJaAlteradosOptional.get().isEmpty()) {
            var listaGet = treinoJaAlteradosOptional.get();

            List<String> nomesDosExerciciosModificados = listaGet.stream()
                    .map(HistoricoDeExercicios::getNome)
                    .toList();

            var treinoDoAlunoDeHojeQueNaoForamAlterados = exercicioDoAlunoRepository
                    .procurarPorExerciciosDoAlunoPeloDiaDaSemanaAtualNAOMODIFICADOS(
                            idAluno,
                            DiaDaSemana.valueOf(dia),
                            nomesDosExerciciosModificados.stream().map(String::toLowerCase).toList()
                    );

            List<HistoricoExercicioModificado> listaDosExerciciosJaModificados = listaGet.stream()
                    .map(HistoricoExercicioModificado::new)
                    .toList();

            listaFinalDeTreinosNaoAlterados = treinoDoAlunoDeHojeQueNaoForamAlterados.stream()
                    .map(DetalhesExercicioDTO::new)
                    .toList();

            return new ListaFinalDosExerciciosDiarios(listaFinalDeTreinosNaoAlterados, listaDosExerciciosJaModificados);
        }

        var treinosdoAlunoparaoDia = exercicioDoAlunoRepository
                .procurarPorExerciciosDoAlunoPeloDiaDaSemanaAtual(aluno, DiaDaSemana.valueOf(dia));

        listaFinalDeTreinosNaoAlterados = treinosdoAlunoparaoDia.stream()
                .map(DetalhesExercicioDTO::new)
                .toList();

        return new ListaFinalDosExerciciosDiarios(listaFinalDeTreinosNaoAlterados, List.of());
    }

    public static Aluno getAlunoOrElseThrow(String login, AlunoRepository alunoRepository) {
        return alunoRepository.findByLogin(login)
                .orElseThrow(() -> new MensagemErroValidacoes("SUBJECT ENVIADO NÃO CORRESPONDENTE A NENHUM ALUNO"));
    }

    public List<TreinoDaSemana> retornarTreinosDaSemanaDoAluno(String tokenJwt) {
        var subject = tokenService.getSubject(tokenJwt);
        var alunoOptional = alunoRepository.findByLogin(subject);

        if (alunoOptional.isPresent()) {
            var aluno = alunoOptional.get();
            List<ExercicioDoAluno> treinoDaSemanas = aluno.getTreinosDoAluno();

            return treinoDaSemanas.stream()
                    .map(t -> new TreinoDaSemana(t.getDiaDaSemana()))
                    .distinct()
                    .toList();
        }

        throw new MensagemErroValidacoes("ALUNO NÃO ENCONTRADO");
    }
}