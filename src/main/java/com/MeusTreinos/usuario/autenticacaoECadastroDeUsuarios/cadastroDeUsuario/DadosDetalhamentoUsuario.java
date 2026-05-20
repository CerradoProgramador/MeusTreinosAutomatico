package com.MeusTreinos.usuario.autenticacaoECadastroDeUsuarios.cadastroDeUsuario;

import com.MeusTreinos.usuario.Usuario;
import jakarta.validation.constraints.NotBlank;

public record DadosDetalhamentoUsuario(
        @NotBlank String login,
        @NotBlank String nome
) {
    public DadosDetalhamentoUsuario(Usuario usuario) {
        this(usuario.getLogin(),
                usuario.getNome());
    }
}
