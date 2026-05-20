package com.MeusTreinos.usuario.autenticacaoECadastroDeUsuarios.cadastroDeUsuario;

import com.MeusTreinos.usuario.autenticacaoECadastroDeUsuarios.cadastroDeUsuario.validadores.ValidadorCadastroUsuario;
import com.MeusTreinos.usuario.Role;
import com.MeusTreinos.usuario.Usuario;
import com.MeusTreinos.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CriacaoUsuario {

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private List<ValidadorCadastroUsuario> validadores;

    public DadosDetalhamentoUsuario cadastrar(DadosCadastroUsuario dados) {

        validadores.forEach(v -> v.validar(dados));

        var senhaCriptografada = passwordEncoder.encode(dados.senha());

        var usuario = new Usuario(dados, senhaCriptografada, LocalDateTime.now(), Role.USER, true);

        repository.save(usuario);

        return new DadosDetalhamentoUsuario(usuario);
    }
}
