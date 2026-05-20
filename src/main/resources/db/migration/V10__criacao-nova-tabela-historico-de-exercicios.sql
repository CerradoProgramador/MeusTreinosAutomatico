CREATE TABLE historico_de_exercicios
(
    id                    BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    nome                  VARCHAR(255) NOT NULL,
    aluno_id              BIGINT       NOT NULL,
    repeticoes            INT          NOT NULL,
    duracao               INT          NOT NULL,
    series                INT          NOT NULL,
    dia_da_semana         INT          NOT NULL,
    agrupamento_do_treino VARCHAR(50),
    descricaoDeTreino     VARCHAR(255),
    CONSTRAINT fk_aluno FOREIGN KEY (aluno_id) REFERENCES alunos (id)
);

