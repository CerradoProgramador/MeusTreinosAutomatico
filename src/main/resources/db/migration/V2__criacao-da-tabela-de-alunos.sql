CREATE TABLE alunos (
                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        peso DOUBLE NOT NULL,
                        altura DOUBLE NOT NULL,
                        descricao_perfil VARCHAR(255),
                        id_usuario BIGINT UNIQUE,

                        CONSTRAINT fk_aluno_usuario FOREIGN KEY (id_usuario) REFERENCES usuarios(id) ON DELETE CASCADE
);