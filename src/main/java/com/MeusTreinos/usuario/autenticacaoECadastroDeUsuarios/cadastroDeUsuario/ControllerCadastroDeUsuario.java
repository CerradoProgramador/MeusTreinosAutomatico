package com.MeusTreinos.usuario.autenticacaoECadastroDeUsuarios.cadastroDeUsuario;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/cadastro")
public class ControllerCadastroDeUsuario {

    @Autowired
    private CriacaoUsuario service;

    @PostMapping("usuarios")
    @Transactional
    public ResponseEntity<DadosDetalhamentoUsuario> cadastrar(@RequestBody @Valid DadosCadastroUsuario dados, UriComponentsBuilder uriBuilder) {
        // O Service já faz as validações, encripta e mapeia para o DTO de detalhamento
        var dto = service.cadastrar(dados);

//        // Cria a URI do novo recurso para o cabeçalho 'Location'
//        var uri = uriBuilder.path("/usuarios/{nome}").buildAndExpand(dto.id()).toUri();


        var uri = uriBuilder.buildAndExpand(dto).toUri();

        return ResponseEntity.created(uri).body(dto);
    }

}
