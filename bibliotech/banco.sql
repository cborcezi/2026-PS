-- BiblioTech: a estrutura do banco de dados.
-- Rodar como administrador, no terminal Linux, de dentro da pasta bibliotech:
--     sudo mariadb < banco.sql
-- Pode rodar quantas vezes quiser: cada comando so faz o que ainda falta.
-- O usuario da aplicacao e a senha dele NAO moram aqui: veja o README.

CREATE DATABASE IF NOT EXISTS bibliotech
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE bibliotech;

CREATE TABLE IF NOT EXISTS livros (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    autor VARCHAR(100) NOT NULL,
    ano INT NOT NULL,
    capa VARCHAR(255) NULL
);

CREATE TABLE IF NOT EXISTS leitores (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    matricula VARCHAR(20) NOT NULL UNIQUE,
    limite_emprestimos INT NOT NULL DEFAULT 3
);

CREATE TABLE IF NOT EXISTS emprestimos (
    id INT AUTO_INCREMENT PRIMARY KEY, 
    livro_id INT NOT NULL,
    leitor_id INT NOT NULL, 
    data_retirada DATE NOT NULL, 
    data_prevista DATE NOT NULL,
    data_devolucao DATE NULL,
    CONSTRAINT fk_emprestimo_livro
        FOREIGN KEY (livro_id) REFERENCES livros(id),
    CONSTRAINT fk_emprestimo_leitor
        FOREIGN KEY (leitor_id) REFERENCES leitores(id)
);

-- Para o banco criado na Aula 42, quando a capa ainda nao existia.
ALTER TABLE livros
    ADD COLUMN IF NOT EXISTS capa VARCHAR(255) NULL;