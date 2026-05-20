package com.MeusTreinos.aluno;

import com.MeusTreinos.Aluno;
import com.MeusTreinos.aluno.dto.DadosDetalhamentoAluno;
import com.MeusTreinos.aluno.dto.DadosCadastroAluno;
import com.MeusTreinos.infra.TokenService;
import com.MeusTreinos.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServiceCriarAluno {

    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private AlunoRepository alunoRepository;
    @Autowired
    private TokenService tokenService;

    public DadosDetalhamentoAluno criarAluno(DadosCadastroAluno dto, String authorization) {

        var subject = tokenService.getSubject(authorization);

        var usuario = usuarioRepository.existePeloLogin(subject);

        if (usuario.isEmpty()) {
            throw new RuntimeException("Usuario Não Existente!");
        }

        var aluno = new Aluno(dto.peso(), dto.altura(), dto.descricaoDePerfil(), dto.tipoDeDor(), usuario.get());

        alunoRepository.save(aluno);

        return new DadosDetalhamentoAluno(aluno);
    }
}
