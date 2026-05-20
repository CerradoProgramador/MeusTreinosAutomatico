//package com.MeusTreinos.controller;
//
//import com.MeusTreinos.controller.cadastroDeUsuario.DadosCadastroUsuario;
//import org.springframework.stereotype.Component;
//
//import java.time.LocalDate;
//import java.time.Period;
//
//@Component
//public class ValidadorIdade implements ValidadorCadastroUsuario {
//
//    @Override
//    public void validar(DadosCadastroUsuario dados) {
//        if (dados.dataDeNascimento() == null) {
//            throw new RuntimeException("A data de nascimento é obrigatória!");
//        }
//
//        var hoje = LocalDate.now();
//        var idade = Period.between(dados.dataDeNascimento(), hoje).getYears();
//
//        if (idade < 12) {
//            throw new RuntimeException("Desculpe, a idade mínima para cadastro é de 12 anos.");
//        }
//
//        if (idade > 110) {
//            throw new RuntimeException("Data de nascimento inválida.");
//        }
//    }
//}
