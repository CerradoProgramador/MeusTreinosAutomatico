package com.MeusTreinos.aluno;

import com.MeusTreinos.aluno.dto.DadosDetalhamentoAluno;
import com.MeusTreinos.aluno.dto.DadosCadastroAluno;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/criacao-de-aluno")
public class ControllerCriacaoAluno {

    @Autowired
    private ServiceCriarAluno serviceCriarAluno;

    @PostMapping
    public ResponseEntity<DadosDetalhamentoAluno> criarAluno(@RequestBody DadosCadastroAluno dto, @RequestHeader("Authorization") String jwt, UriComponentsBuilder uriBuilder) {

        var criacao = serviceCriarAluno.criarAluno(dto, jwt.replace("Bearer ", ""));

        var uri = uriBuilder.buildAndExpand(criacao).toUri();

        return ResponseEntity.created(uri).body(criacao);

    }

}
