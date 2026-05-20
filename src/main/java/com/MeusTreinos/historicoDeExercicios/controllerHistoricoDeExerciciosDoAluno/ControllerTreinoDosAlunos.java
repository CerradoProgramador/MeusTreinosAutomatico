package com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno;

import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.dto.novosHistoricos.DadosCriacaoNovoHistorico;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.dto.novosHistoricos.HistoricoDeExercicioCriado;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.dto.ListaFinalDosExerciciosDiarios;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.dto.modificacaoHistoricos.DadosNovaModificacao;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.service.ServiceAtualizacaoDoExercicio;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.service.ServiceListaDosTreinos;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.service.ServicechangeWorkout;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.service.dtos.HExercicioModificado;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/treinos")
public class ControllerTreinoDosAlunos {


    @Autowired
    private ServiceAtualizacaoDoExercicio serviceAtualizacaoDoExercicio;
    @Autowired
    private ServiceListaDosTreinos serviceListaDosTreinos;
    @Autowired
    private ServicechangeWorkout servicechangeWorkout;


    @PostMapping("salvarNovoHistorico")
    @Transactional
    public ResponseEntity<List<HistoricoDeExercicioCriado>> atualizarColunaDoExercicioDaAcademia(@RequestHeader("Authorization") String authorization, @RequestBody @Valid List<DadosCriacaoNovoHistorico> atualizacao) {
        var dto = serviceAtualizacaoDoExercicio.colocarHistoricodoExercicio(authorization.replace("Bearer ", ""), atualizacao);

        return ResponseEntity.status(201).body(dto);
    }


    @PutMapping("modificarHistorico")
    @Transactional
    public ResponseEntity<List<HExercicioModificado>> atualizarVariosHExercicios(@RequestHeader("Authorization") String authorization, @RequestBody @Valid List<DadosNovaModificacao> lista) {

        var dto = servicechangeWorkout.trocarVariasvezesHistoricodoaluno(authorization.replace("Bearer ", ""), lista);

        return ResponseEntity.ok(dto);
    }

    @GetMapping("/dia")
    public ResponseEntity<ListaFinalDosExerciciosDiarios> treinoDoDia(@RequestHeader("Authorization") String authorization, @RequestParam("data") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataDoTreino) {
        var tokenJwt = authorization.replace("Bearer ", "");

        var dto = serviceListaDosTreinos.retornarLista(tokenJwt, dataDoTreino);

        return ResponseEntity.ok(dto);
    }

    @GetMapping("/semana")
    public ResponseEntity<List<TreinoDaSemana>> treinoDaSemana(@RequestHeader("Authorization") String authorization) {

        var dto = serviceListaDosTreinos.retornarTreinosDaSemanaDoAluno(authorization.replace("Bearer ", ""));

        return ResponseEntity.ok(dto);

    }


}
