-- =====================================================================
-- Closet Diary - Script de Criação do Banco de Dados (MySQL 8.0+)
-- =====================================================================

CREATE DATABASE IF NOT EXISTS closet_diary
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE closet_diary;

-- Tabela única representando a hierarquia Peca -> Roupa / Calcado / Acessorio
CREATE TABLE IF NOT EXISTS peca (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    marca VARCHAR(80) NOT NULL,
    cor VARCHAR(50) NOT NULL,
    tamanho VARCHAR(20) NOT NULL,
    material VARCHAR(80) NOT NULL,
    ocasiao VARCHAR(80) NOT NULL,
    tipo VARCHAR(20) NOT NULL,

    -- Atributos específicos de Roupa
    tipo_manga VARCHAR(50) NULL,
    estampa VARCHAR(60) NULL,
    comprimento VARCHAR(40) NULL,

    -- Atributos específicos de Calcado
    numeracao INT NULL,
    tipo_salto VARCHAR(50) NULL,
    estilo VARCHAR(50) NULL,

    -- Atributos específicos de Acessorio
    categoria VARCHAR(50) NULL,
    fechamento VARCHAR(50) NULL,

    CONSTRAINT chk_peca_tipo CHECK (tipo IN ('ROUPA', 'CALCADO', 'ACESSORIO'))
);
