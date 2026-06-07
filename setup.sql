-- Cria banco e tabelas para o projeto EstudantilPro
CREATE DATABASE IF NOT EXISTS estudantil;
USE estudantil;

CREATE TABLE IF NOT EXISTS veiculo (
  id INT AUTO_INCREMENT PRIMARY KEY,
  modelo VARCHAR(100) NOT NULL,
  placa VARCHAR(20) NOT NULL
);

CREATE TABLE IF NOT EXISTS rota (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nome VARCHAR(100) NOT NULL,
  horario_partida TIME,
  capacidade_maxima INT,
  ativa BOOLEAN,
  id_veiculo INT,
  FOREIGN KEY (id_veiculo) REFERENCES veiculo(id) ON DELETE SET NULL
);

-- Dados de exemplo
INSERT INTO veiculo (modelo, placa) VALUES ('Micro-Ônibus 20L', 'ABC-1234');
INSERT INTO veiculo (modelo, placa) VALUES ('Van Escolar', 'DEF-5678');

INSERT INTO rota (nome, horario_partida, capacidade_maxima, ativa, id_veiculo) VALUES
('Rota Centro - Norte', '07:30:00', 40, TRUE, 1),
('Rota Leste - Sul', '08:15:00', 30, TRUE, 2);
