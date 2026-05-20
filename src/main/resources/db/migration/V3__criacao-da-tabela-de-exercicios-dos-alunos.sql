CREATE TABLE exercicios_dos_alunos (
                                     id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                     nome VARCHAR(100) NOT NULL,
                                     repeticoes INT NOT NULL,
                                     series INT NOT NULL,
                                     tempo_de_descanso INT,
                                     descricao_treino VARCHAR(255),
                                     data_criacao DATE DEFAULT (CURRENT_DATE),
                                     data_vencimento DATE,
                                     grupo_muscular VARCHAR(50),
                                     dia_da_semana VARCHAR(20),
                                     aluno_id BIGINT,

                                     CONSTRAINT fk_exercicio_aluno FOREIGN KEY (aluno_id) REFERENCES alunos(id) ON DELETE CASCADE
);