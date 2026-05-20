package com.MeusTreinos.usuario.autenticacaoECadastroDeUsuarios.cadastroDeUsuario.validadores;

import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.erros.MensagemErroValidacoes;
import com.MeusTreinos.usuario.UsuarioRepository;
import com.MeusTreinos.usuario.autenticacaoECadastroDeUsuarios.cadastroDeUsuario.DadosCadastroUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidadorLoginUnico implements ValidadorCadastroUsuario {

    @Autowired
    private UsuarioRepository repository;

    @Override
    public void validar(DadosCadastroUsuario dados) {
        if (repository.existsByLogin(dados.login())) {
            throw new MensagemErroValidacoes("Erro: Este login já está a ser utilizado por outro utilizador.");
        }
    }


}
