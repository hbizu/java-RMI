CREATE DATABASE IF NOT EXISTS tp1_ppd;
USE tp1_ppd;

CREATE TABLE IF NOT EXISTS gabarito (
    id_da_questao INT PRIMARY KEY,
    resposta_correta VARCHAR(1)
);

INSERT INTO gabarito (id_da_questao, resposta_correta) VALUES
(1, 'A'),
(2, 'C'),
(3, 'B'),
(4, 'E'),
(5, 'D');

CREATE TABLE IF NOT EXISTS respostas_dos_usuarios (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome_do_usuario VARCHAR(50),
    resposta_q1 VARCHAR(1),
    resposta_q2 VARCHAR(1),
    resposta_q3 VARCHAR(1),
    resposta_q4 VARCHAR(1),
    resposta_q5 VARCHAR(1),
    nota_final INT
);

SELECT * FROM respostas_dos_usuarios;


