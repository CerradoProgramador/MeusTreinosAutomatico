CREATE TABLE aluno_dores (
                             aluno_id BIGINT NOT NULL,
                             area_afetada VARCHAR(50),
                             nivel_dor INT,
                             descricao_da_dor VARCHAR(255),

                             CONSTRAINT fk_dores_aluno FOREIGN KEY (aluno_id) REFERENCES alunos(id) ON DELETE CASCADE
);