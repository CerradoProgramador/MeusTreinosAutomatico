//package com.MeusTreinos.controller;
//
//import com.MeusTreinos.usuario.UsuarioRepository;
//import com.MeusTreinos.controller.cadastroDeUsuario.DadosCadastroUsuario;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;
//
//@Component
//public class ValidadorEmailUnico implements ValidadorCadastroUsuario {
//
//    @Autowired
//    private UsuarioRepository repository;
//
//    @Override
//    public void validar(DadosCadastroUsuario dados) {
//        if (repository.existsByEmail(dados.email())) {
//            throw new RuntimeException("Erro: Já existe uma conta registada com este e-mail.");
//        }
//    }
//}
