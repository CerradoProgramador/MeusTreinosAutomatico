package com.MeusTreinos.usuario.autenticacaoECadastroDeUsuarios.cadastroDeUsuario;

import jakarta.validation.constraints.NotBlank;

public record DadosCadastroUsuario(
        @NotBlank(message = "Login é obrigatório")
        String login,

        @NotBlank(message = "Senha é obrigatória")
        String senha,

        @NotBlank(message = "Nome é obrigatório")
        String nome
) {
}