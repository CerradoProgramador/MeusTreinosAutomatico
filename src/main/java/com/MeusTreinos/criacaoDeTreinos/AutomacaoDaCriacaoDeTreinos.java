package com.MeusTreinos.criacaoDeTreinos;

import com.MeusTreinos.Aluno;
import com.MeusTreinos.aluno.*;
import com.MeusTreinos.aluno.exerciciosDoAluno.ExercicioDoAlunoRepository;
import com.MeusTreinos.criacaoDeTreinos.dto.DadosSolicitacaoParaCriacaoDoTreino;
import com.MeusTreinos.criacaoDeTreinos.dto.DetalhamentoTreinoCriado;
import com.MeusTreinos.historicoDeExercicios.controllerHistoricoDeExerciciosDoAluno.erros.MensagemErroValidacoes;
import com.MeusTreinos.catalogoExercicios.Dificuldade;
import com.MeusTreinos.catalogoExercicios.ExercicioCatalogo;
import com.MeusTreinos.catalogoExercicios.ExercicioCatalogoRepository;
import com.MeusTreinos.infra.TokenService;
import com.MeusTreinos.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class AutomacaoDaCriacaoDeTreinos {

    @Autowired
    private TokenService tokenService;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private ExercicioCatalogoRepository exercicioCatalogoRepository;
    @Autowired
    private AlunoRepository alunoRepository;
    @Autowired
    private ExercicioDoAlunoRepository exercicioDoAlunoRepository;

    public List<DetalhamentoTreinoCriado> automatizarTreino(DadosSolicitacaoParaCriacaoDoTreino dto, String jwt) {
        var subject = tokenService.getSubject(jwt);

        if (usuarioRepository.existePeloLogin(subject).isEmpty()) {
            throw new RuntimeException("Usuario Não foi Encontrado");
        }

        var getAluno = alunoRepository.findPeloUsuario(subject)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado para o usuário logado."));

        var alunoPossuiExercicios = exercicioCatalogoRepository.findByAlunoId(getAluno.getId());

        if (alunoPossuiExercicios.isPresent()) {
            throw new MensagemErroValidacoes("Este User Já possui algum exercicio!");
        }

        var alunoId = getAluno.getId();
        var dificuldade = dto.dificuldade();
        var dias = dto.diasDisponiveis();


        //TODO CRIAR TREINOS FOCADOS PARA PERNAS

        if (dias == 1) {
            if (dificuldade.equals(Dificuldade.INICIANTE)) return mapearParaDto(criarFullBodyIniciante(getAluno));
            if (dificuldade.equals(Dificuldade.INTERMEDIARIO)) return mapearParaDto(criarFullBodyIntermediario(getAluno));
            if (dificuldade.equals(Dificuldade.AVANCADO)) return mapearParaDto(criarFullBodyAvancado(getAluno));
        } else if (dias == 2) {
            if (dificuldade.equals(Dificuldade.INICIANTE)) return mapearParaDto(criarABIniciante(getAluno));
            if (dificuldade.equals(Dificuldade.INTERMEDIARIO)) return mapearParaDto(criarABIntermediario(getAluno));
            if (dificuldade.equals(Dificuldade.AVANCADO)) return mapearParaDto(criarABAvancado(getAluno));
        } else if (dias == 3) {
            if (dificuldade.equals(Dificuldade.INICIANTE)) return mapearParaDto(criarABCIniciante(getAluno));
            if (dificuldade.equals(Dificuldade.INTERMEDIARIO)) return mapearParaDto(criarABCIntermediario(getAluno));
            if (dificuldade.equals(Dificuldade.AVANCADO)) return mapearParaDto(criarABCAvancado(getAluno));
        } else if (dias == 4) {
            if (dificuldade.equals(Dificuldade.INICIANTE)) return mapearParaDto(criarABCDIniciante(getAluno));
            if (dificuldade.equals(Dificuldade.INTERMEDIARIO)) return mapearParaDto(criarABCDIntermediario(getAluno));
            if (dificuldade.equals(Dificuldade.AVANCADO)) return mapearParaDto(criarABCDAvancado(getAluno));
        } else if (dias >= 5) {
            if (dificuldade.equals(Dificuldade.INICIANTE)) return mapearParaDto(criarABCDEIniciante(getAluno));
            if (dificuldade.equals(Dificuldade.INTERMEDIARIO)) return mapearParaDto(criarABCDEIntermediario(getAluno));
            if (dificuldade.equals(Dificuldade.AVANCADO)) return mapearParaDto(criarABCDEAvancado(getAluno));
        }

        throw new RuntimeException("Combinação de dias e dificuldade não suportada.");
    }

    private List<DetalhamentoTreinoCriado> mapearParaDto(List<ExercicioDoAluno> exerciciosGerados) {
        return exerciciosGerados.stream()
                .map(DetalhamentoTreinoCriado::new)
                .toList();
    }

    // MÉTODOS AUXILIARES OTIMIZADOS

    private void adicionarExercicios(List<ExercicioDoAluno> treino, Aluno aluno, DiaDaSemana dia, AgrupamentoDoTreino agrupamento, String descricaoTreino, Long... idsCatalogo) {
        // Agora o ifPresent previne o NullPointerException caso o ID não exista na base de dados
        for (Long id : idsCatalogo) {
            exercicioCatalogoRepository.findById(id).ifPresent(catalogo -> {
                treino.add(montarExercicioAluno(catalogo, aluno, dia, agrupamento, descricaoTreino));
            });
        }
    }

    private ExercicioDoAluno montarExercicioAluno(ExercicioCatalogo catalogo, Aluno aluno, DiaDaSemana dia, AgrupamentoDoTreino agrupamento, String descricaoTreino) {
        ExercicioDoAluno exAluno = new ExercicioDoAluno();
        exAluno.setNome(catalogo.getNome());
        exAluno.setGrupoMuscular(catalogo.getGrupoMuscular());
        exAluno.setSeries(3);
        exAluno.setRepeticoes(12);
        exAluno.setTempoDeDescanso(60);

        exAluno.setLinkDoVideo(catalogo.getLinkVideoExecucao());

        exAluno.setAgrupamentoDoTreino(agrupamento);
        exAluno.setDescricaoTreino(descricaoTreino);
        exAluno.setDiaDaSemana(dia);
        exAluno.setAluno(aluno);
        exAluno.setDataCriacao(LocalDate.now());
        exAluno.setDataVencimento(LocalDate.now().plusMonths(1));

        exercicioDoAlunoRepository.save(exAluno);
        return exAluno;
    }

    // ====================================================================================
    // 1 DIA - FULLBODY
    // ====================================================================================
    public List<ExercicioDoAluno> criarFullBodyIniciante(Aluno aluno) {
        List<ExercicioDoAluno> treino = new ArrayList<>();
        adicionarExercicios(treino, aluno, DiaDaSemana.SEGUNDA, AgrupamentoDoTreino.FULLBODY, "TREINO_UNICO_FULLBODY",
                178L, 89L, 99L, 84L, 140L); // Peito Maq, Puxada, Leg Press, Face Pull, Esteira
        return treino;
    }

    public List<ExercicioDoAluno> criarFullBodyIntermediario(Aluno aluno) {
        List<ExercicioDoAluno> treino = new ArrayList<>();
        adicionarExercicios(treino, aluno, DiaDaSemana.SEGUNDA, AgrupamentoDoTreino.FULLBODY, "TREINO_UNICO_FULLBODY",
                69L, 90L, 98L, 79L, 142L); // Supino, Remada, Agachamento, Desenv, Eliptico
        return treino;
    }

    public List<ExercicioDoAluno> criarFullBodyAvancado(Aluno aluno) {
        List<ExercicioDoAluno> treino = new ArrayList<>();
        adicionarExercicios(treino, aluno, DiaDaSemana.SEGUNDA, AgrupamentoDoTreino.FULLBODY, "TREINO_UNICO_FULLBODY",
                70L, 88L, 105L, 81L, 147L); // Supino Inc, Barra Fixa, Bulgaro, Elev Lat, Burpee
        return treino;
    }

    // ====================================================================================
    // 2 DIAS - AB
    // ====================================================================================
    public List<ExercicioDoAluno> criarABIniciante(Aluno aluno) {
        List<ExercicioDoAluno> treino = new ArrayList<>();
        adicionarExercicios(treino, aluno, DiaDaSemana.SEGUNDA, AgrupamentoDoTreino.A, "TREINO_A_SUPERIORES",
                178L, 89L, 82L, 63L, 113L);
        adicionarExercicios(treino, aluno, DiaDaSemana.QUARTA, AgrupamentoDoTreino.B, "TREINO_B_INFERIORES",
                99L, 101L, 102L, 132L, 122L);
        return treino;
    }

    public List<ExercicioDoAluno> criarABIntermediario(Aluno aluno) {
        List<ExercicioDoAluno> treino = new ArrayList<>();
        adicionarExercicios(treino, aluno, DiaDaSemana.SEGUNDA, AgrupamentoDoTreino.A, "TREINO_A_SUPERIORES",
                69L, 90L, 79L, 59L, 112L);
        adicionarExercicios(treino, aluno, DiaDaSemana.QUARTA, AgrupamentoDoTreino.B, "TREINO_B_INFERIORES",
                98L, 100L, 109L, 135L, 124L);
        return treino;
    }

    public List<ExercicioDoAluno> criarABAvancado(Aluno aluno) {
        List<ExercicioDoAluno> treino = new ArrayList<>();
        adicionarExercicios(treino, aluno, DiaDaSemana.SEGUNDA, AgrupamentoDoTreino.A, "TREINO_A_SUPERIORES",
                70L, 88L, 81L, 68L, 120L);
        adicionarExercicios(treino, aluno, DiaDaSemana.QUARTA, AgrupamentoDoTreino.B, "TREINO_B_INFERIORES",
                105L, 92L, 111L, 136L, 130L);
        return treino;
    }

    // ====================================================================================
    // 3 DIAS - ABC
    // ====================================================================================
    public List<ExercicioDoAluno> criarABCIniciante(Aluno aluno) {
        List<ExercicioDoAluno> treino = new ArrayList<>();
        adicionarExercicios(treino, aluno, DiaDaSemana.SEGUNDA, AgrupamentoDoTreino.A, "TREINO_A_PUSH", 178L, 75L, 113L, 82L);
        adicionarExercicios(treino, aluno, DiaDaSemana.QUARTA, AgrupamentoDoTreino.B, "TREINO_B_PULL", 89L, 93L, 63L, 83L);
        adicionarExercicios(treino, aluno, DiaDaSemana.SEXTA, AgrupamentoDoTreino.C, "TREINO_C_LEGS", 99L, 101L, 102L, 132L);
        return treino;
    }

    public List<ExercicioDoAluno> criarABCIntermediario(Aluno aluno) {
        List<ExercicioDoAluno> treino = new ArrayList<>();
        adicionarExercicios(treino, aluno, DiaDaSemana.SEGUNDA, AgrupamentoDoTreino.A, "TREINO_A_PUSH", 69L, 70L, 112L, 79L);
        adicionarExercicios(treino, aluno, DiaDaSemana.QUARTA, AgrupamentoDoTreino.B, "TREINO_B_PULL", 90L, 91L, 59L, 60L);
        adicionarExercicios(treino, aluno, DiaDaSemana.SEXTA, AgrupamentoDoTreino.C, "TREINO_C_LEGS", 98L, 100L, 104L, 135L);
        return treino;
    }

    public List<ExercicioDoAluno> criarABCAvancado(Aluno aluno) {
        List<ExercicioDoAluno> treino = new ArrayList<>();
        adicionarExercicios(treino, aluno, DiaDaSemana.SEGUNDA, AgrupamentoDoTreino.A, "TREINO_A_PUSH", 71L, 74L, 119L, 81L);
        adicionarExercicios(treino, aluno, DiaDaSemana.QUARTA, AgrupamentoDoTreino.B, "TREINO_B_PULL", 88L, 92L, 68L, 64L);
        adicionarExercicios(treino, aluno, DiaDaSemana.SEXTA, AgrupamentoDoTreino.C, "TREINO_C_LEGS", 105L, 109L, 111L, 136L);
        return treino;
    }

    // ====================================================================================
    // 4 DIAS - ABCD
    // ====================================================================================
    public List<ExercicioDoAluno> criarABCDIniciante(Aluno aluno) {
        List<ExercicioDoAluno> treino = new ArrayList<>();
        adicionarExercicios(treino, aluno, DiaDaSemana.SEGUNDA, AgrupamentoDoTreino.A, "TREINO_A_PEITO_TRICEPS", 178L, 75L, 113L, 115L);
        adicionarExercicios(treino, aluno, DiaDaSemana.TERCA, AgrupamentoDoTreino.B, "TREINO_B_COSTAS_BICEPS", 89L, 93L, 63L, 66L);
        adicionarExercicios(treino, aluno, DiaDaSemana.QUINTA, AgrupamentoDoTreino.C, "TREINO_C_PERNAS", 99L, 101L, 102L, 132L);
        adicionarExercicios(treino, aluno, DiaDaSemana.SEXTA, AgrupamentoDoTreino.D, "TREINO_D_OMBRO_CORE", 82L, 84L, 124L, 122L);
        return treino;
    }

    public List<ExercicioDoAluno> criarABCDIntermediario(Aluno aluno) {
        List<ExercicioDoAluno> treino = new ArrayList<>();
        adicionarExercicios(treino, aluno, DiaDaSemana.SEGUNDA, AgrupamentoDoTreino.A, "TREINO_A_PEITO_TRICEPS", 69L, 70L, 112L, 116L);
        adicionarExercicios(treino, aluno, DiaDaSemana.TERCA, AgrupamentoDoTreino.B, "TREINO_B_COSTAS_BICEPS", 90L, 91L, 59L, 60L);
        adicionarExercicios(treino, aluno, DiaDaSemana.QUINTA, AgrupamentoDoTreino.C, "TREINO_C_PERNAS", 98L, 100L, 104L, 135L);
        adicionarExercicios(treino, aluno, DiaDaSemana.SEXTA, AgrupamentoDoTreino.D, "TREINO_D_OMBRO_CORE", 79L, 81L, 125L, 128L);
        return treino;
    }

    public List<ExercicioDoAluno> criarABCDAvancado(Aluno aluno) {
        List<ExercicioDoAluno> treino = new ArrayList<>();
        adicionarExercicios(treino, aluno, DiaDaSemana.SEGUNDA, AgrupamentoDoTreino.A, "TREINO_A_PEITO_TRICEPS", 74L, 78L, 119L, 120L);
        adicionarExercicios(treino, aluno, DiaDaSemana.TERCA, AgrupamentoDoTreino.B, "TREINO_B_COSTAS_BICEPS", 88L, 92L, 68L, 64L);
        adicionarExercicios(treino, aluno, DiaDaSemana.QUINTA, AgrupamentoDoTreino.C, "TREINO_C_PERNAS", 105L, 109L, 111L, 136L);
        adicionarExercicios(treino, aluno, DiaDaSemana.SEXTA, AgrupamentoDoTreino.D, "TREINO_D_OMBRO_CORE", 85L, 86L, 123L, 130L);
        return treino;
    }

    // ====================================================================================
    // 5 DIAS - ABCDE
    // ====================================================================================
    public List<ExercicioDoAluno> criarABCDEIniciante(Aluno aluno) {
        List<ExercicioDoAluno> treino = new ArrayList<>();
        adicionarExercicios(treino, aluno, DiaDaSemana.SEGUNDA, AgrupamentoDoTreino.A, "TREINO_A_PEITO", 178L, 75L, 76L);
        adicionarExercicios(treino, aluno, DiaDaSemana.TERCA, AgrupamentoDoTreino.B, "TREINO_B_COSTAS", 89L, 93L, 94L);
        adicionarExercicios(treino, aluno, DiaDaSemana.QUARTA, AgrupamentoDoTreino.C, "TREINO_C_PERNAS", 99L, 101L, 102L, 132L);
        adicionarExercicios(treino, aluno, DiaDaSemana.QUINTA, AgrupamentoDoTreino.D, "TREINO_D_OMBRO", 82L, 83L, 84L);
        adicionarExercicios(treino, aluno, DiaDaSemana.SEXTA, AgrupamentoDoTreino.E, "TREINO_E_BRACOS", 63L, 66L, 113L, 115L);
        return treino;
    }

    public List<ExercicioDoAluno> criarABCDEIntermediario(Aluno aluno) {
        List<ExercicioDoAluno> treino = new ArrayList<>();
        adicionarExercicios(treino, aluno, DiaDaSemana.SEGUNDA, AgrupamentoDoTreino.A, "TREINO_A_PEITO", 69L, 70L, 72L);
        adicionarExercicios(treino, aluno, DiaDaSemana.TERCA, AgrupamentoDoTreino.B, "TREINO_B_COSTAS", 90L, 91L, 97L);
        adicionarExercicios(treino, aluno, DiaDaSemana.QUARTA, AgrupamentoDoTreino.C, "TREINO_C_PERNAS", 98L, 100L, 104L, 135L);
        adicionarExercicios(treino, aluno, DiaDaSemana.QUINTA, AgrupamentoDoTreino.D, "TREINO_D_OMBRO", 79L, 81L, 87L);
        adicionarExercicios(treino, aluno, DiaDaSemana.SEXTA, AgrupamentoDoTreino.E, "TREINO_E_BRACOS", 59L, 60L, 112L, 116L);
        return treino;
    }

    public List<ExercicioDoAluno> criarABCDEAvancado(Aluno aluno) {
        List<ExercicioDoAluno> treino = new ArrayList<>();
        adicionarExercicios(treino, aluno, DiaDaSemana.SEGUNDA, AgrupamentoDoTreino.A, "TREINO_A_PEITO", 74L, 78L, 71L);
        adicionarExercicios(treino, aluno, DiaDaSemana.TERCA, AgrupamentoDoTreino.B, "TREINO_B_COSTAS", 88L, 92L, 96L);
        adicionarExercicios(treino, aluno, DiaDaSemana.QUARTA, AgrupamentoDoTreino.C, "TREINO_C_PERNAS", 105L, 109L, 111L, 136L);
        adicionarExercicios(treino, aluno, DiaDaSemana.QUINTA, AgrupamentoDoTreino.D, "TREINO_D_OMBRO", 85L, 86L, 150L);
        adicionarExercicios(treino, aluno, DiaDaSemana.SEXTA, AgrupamentoDoTreino.E, "TREINO_E_BRACOS", 68L, 64L, 119L, 120L);
        return treino;
    }
}