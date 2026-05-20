package com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.erros;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@RestControllerAdvice
public class TratadorDeErros {

    @ExceptionHandler(MensagemErroValidacoes.class)
    public ResponseEntity<DadosErroSimples> tratarErroRegraDeNegocio(MensagemErroValidacoes ex) {
        return ResponseEntity.badRequest().body(new DadosErroSimples(ex.getMessage()));
    }

    private record DadosErroSimples(String mensagem) {}

}
