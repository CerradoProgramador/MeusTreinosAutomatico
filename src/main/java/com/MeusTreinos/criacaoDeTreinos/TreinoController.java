package com.MeusTreinos.criacaoDeTreinos;

import com.MeusTreinos.criacaoDeTreinos.dto.DadosSolicitacaoParaCriacaoDoTreino;
import com.MeusTreinos.criacaoDeTreinos.dto.DetalhamentoTreinoCriado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/treinos")
public class TreinoController {

    @Autowired
    private AutomacaoDaCriacaoDeTreinos automacaoDaCriacaoDeTreinos;

    @PostMapping("/gerar-padrao")
    public ResponseEntity<List<DetalhamentoTreinoCriado>> gerarTreinoPadrao(@RequestBody DadosSolicitacaoParaCriacaoDoTreino dados, @RequestHeader("Authorization") String authorization) {
        var treinoGerado = automacaoDaCriacaoDeTreinos.automatizarTreino(dados, authorization.replace("Bearer ", ""));


        return ResponseEntity.status(HttpStatus.CREATED).body(treinoGerado);
    }
}
