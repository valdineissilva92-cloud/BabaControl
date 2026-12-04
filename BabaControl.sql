CREATE DATABASE babacontrol;

USE babacontrol;

CREATE TABLE jogador (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    telefone VARCHAR(20) NOT NULL,
    data_nascimento VARCHAR(10),
    status VARCHAR(20)
);

CREATE TABLE partida (
    id INT AUTO_INCREMENT PRIMARY KEY,
    data VARCHAR(10) NOT NULL,
    horario VARCHAR(5) NOT NULL,
    local VARCHAR(100) NOT NULL,
    adversario VARCHAR(100) NOT NULL
);

CREATE TABLE presenca (
    id INT AUTO_INCREMENT PRIMARY KEY,
    jogador_id INT NOT NULL,
    partida_id INT NOT NULL,
    presente BOOLEAN NOT NULL,
    
    FOREIGN KEY (jogador_id) REFERENCES jogador(id),
    FOREIGN KEY (partida_id) REFERENCES partida(id)
);

CREATE TABLE pagamento (
    id INT AUTO_INCREMENT PRIMARY KEY,
    jogador_id INT NOT NULL,
    mes_referencia VARCHAR(20) NOT NULL,
    valor DECIMAL(10,2) NOT NULL,
    status VARCHAR(20) NOT NULL,

    FOREIGN KEY (jogador_id) REFERENCES jogador(id)
);

SELECT * FROM jogador;
SELECT * FROM partida;
SELECT * FROM presenca;
SELECT * FROM pagamento;








