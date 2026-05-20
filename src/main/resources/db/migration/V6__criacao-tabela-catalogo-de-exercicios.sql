CREATE TABLE catalogo_de_exercicios
(
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome                VARCHAR(100) NOT NULL UNIQUE,
    descricao           TEXT,
    grupo_muscular      VARCHAR(50)  NOT NULL,
    link_do_video VARCHAR(255),
    dificuldade         VARCHAR(20)
);