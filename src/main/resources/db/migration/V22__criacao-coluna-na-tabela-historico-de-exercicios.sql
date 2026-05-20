ALTER TABLE historico_de_exercicios
CHANGE COLUMN dia_da_semana data_de_modificacao DATE NOT NULL;

ALTER TABLE historico_de_exercicios
ADD COLUMN dia_da_semana VARCHAR(50) NOT NULL;