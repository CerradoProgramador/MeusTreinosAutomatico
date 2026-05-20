CREATE TABLE usuarios (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          login VARCHAR(150) NOT NULL UNIQUE,
                          senha VARCHAR(255) NOT NULL,
                          email VARCHAR(150) NOT NULL UNIQUE,
                          role VARCHAR(50) NOT NULL,
                          token_usuarios VARCHAR(255),
                          usuario_verificado TINYINT(1) NOT NULL DEFAULT 0,
                          nome VARCHAR(150),
                          data_aniversario DATE,
                          numero_do_usuario VARCHAR(50)
);