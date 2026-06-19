-- Script SQL para criar o banco de dados BD_REST
-- Executar no HeidiSQL, MySQL Workbench ou terminal MySQL

CREATE DATABASE IF NOT EXISTS bd_rest
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE bd_rest;

-- A tabela tb_produto sera criada automaticamente pelo Hibernate
-- via spring.jpa.hibernate.ddl-auto=update
-- Mas segue o DDL equivalente para referencia:

-- CREATE TABLE IF NOT EXISTS tb_produto (
--     id BIGINT AUTO_INCREMENT PRIMARY KEY,
--     nome VARCHAR(100) NOT NULL,
--     descricao VARCHAR(255),
--     preco DOUBLE NOT NULL,
--     quantidade INT NOT NULL,
--     peso DOUBLE,
--     tamanho VARCHAR(50)
-- ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
