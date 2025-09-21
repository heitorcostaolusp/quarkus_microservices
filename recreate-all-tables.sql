-- =====================================================
-- SCRIPT PARA RECRIAR TODAS AS TABELAS DOS MICROSERVIÇOS
-- =====================================================

-- =====================================================
-- SERVIÇO ALUNO
-- =====================================================

-- Drop existing tables and sequences
DROP TABLE IF EXISTS TB_ALUNO CASCADE;
DROP SEQUENCE IF EXISTS SEQ_ALUNO;

-- Create sequence
CREATE SEQUENCE SEQ_ALUNO START WITH 1 INCREMENT BY 1;

-- Create TB_ALUNO table
CREATE TABLE TB_ALUNO (
    ID_ALUNO BIGINT NOT NULL DEFAULT nextval('SEQ_ALUNO'),
    NOME VARCHAR(100) NOT NULL,
    MATRICULA VARCHAR(20) NOT NULL UNIQUE,
    DATA_NASCIMENTO DATE,
    EMAIL VARCHAR(100),
    TELEFONE VARCHAR(20),
    CTR_USU_INC BIGINT,
    CTR_DTH_INC TIMESTAMP,
    CTR_NRO_IP_INC VARCHAR(15),
    CTR_USU_ATU BIGINT,
    CTR_DTH_ATU TIMESTAMP,
    CTR_NRO_IP_ATU VARCHAR(15),
    PRIMARY KEY (ID_ALUNO)
);

-- =====================================================
-- SERVIÇO PROFESSOR
-- =====================================================

-- Drop existing tables and sequences
DROP TABLE IF EXISTS TB_PROFESSOR CASCADE;
DROP SEQUENCE IF EXISTS SEQ_PROFESSOR;

-- Create sequence
CREATE SEQUENCE SEQ_PROFESSOR START WITH 1 INCREMENT BY 1;

-- Create TB_PROFESSOR table
CREATE TABLE TB_PROFESSOR (
    ID_PROFESSOR BIGINT NOT NULL DEFAULT nextval('SEQ_PROFESSOR'),
    NOME VARCHAR(100) NOT NULL,
    MATRICULA VARCHAR(20) NOT NULL UNIQUE,
    EMAIL VARCHAR(100),
    ESPECIALIDADE VARCHAR(50),
    CTR_USU_INC BIGINT,
    CTR_DTH_INC TIMESTAMP,
    CTR_NRO_IP_INC VARCHAR(15),
    CTR_USU_ATU BIGINT,
    CTR_DTH_ATU TIMESTAMP,
    CTR_NRO_IP_ATU VARCHAR(15),
    PRIMARY KEY (ID_PROFESSOR)
);

-- =====================================================
-- SERVIÇO ESCOLA
-- =====================================================

-- Drop existing tables and sequences
DROP TABLE IF EXISTS TB_ESCOLA_TURMA_ALUNO CASCADE;
DROP TABLE IF EXISTS TB_ESCOLA_TURMA CASCADE;
DROP TABLE IF EXISTS TB_ESCOLA CASCADE;
DROP SEQUENCE IF EXISTS SEQ_ESCOLA_TURMA;
DROP SEQUENCE IF EXISTS SEQ_ESCOLA;

-- Create sequences
CREATE SEQUENCE SEQ_ESCOLA START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE SEQ_ESCOLA_TURMA START WITH 1 INCREMENT BY 1;

-- Create TB_ESCOLA table
CREATE TABLE TB_ESCOLA (
    ID_ESCOLA BIGINT NOT NULL DEFAULT nextval('SEQ_ESCOLA'),
    NOME_ESCOLA VARCHAR(100) NOT NULL,
    CTR_USU_INC BIGINT,
    CTR_DTH_INC TIMESTAMP,
    CTR_NRO_IP_INC VARCHAR(15),
    CTR_USU_ATU BIGINT,
    CTR_DTH_ATU TIMESTAMP,
    CTR_NRO_IP_ATU VARCHAR(15),
    PRIMARY KEY (ID_ESCOLA)
);

-- Create TB_ESCOLA_TURMA table
CREATE TABLE TB_ESCOLA_TURMA (
    ID_ESCOLA_TURMA BIGINT NOT NULL DEFAULT nextval('SEQ_ESCOLA_TURMA'),
    ID_ESCOLA BIGINT NOT NULL,
    NOME_TURMA VARCHAR(100) NOT NULL,
    PERIODO VARCHAR(20),
    ANO INTEGER,
    ID_PROFESSOR BIGINT NOT NULL,
    CTR_USU_INC BIGINT,
    CTR_DTH_INC TIMESTAMP,
    CTR_NRO_IP_INC VARCHAR(15),
    CTR_USU_ATU BIGINT,
    CTR_DTH_ATU TIMESTAMP,
    CTR_NRO_IP_ATU VARCHAR(15),
    PRIMARY KEY (ID_ESCOLA_TURMA),
    FOREIGN KEY (ID_ESCOLA) REFERENCES TB_ESCOLA(ID_ESCOLA)
);

-- Create TB_ESCOLA_TURMA_ALUNO table (for ElementCollection)
CREATE TABLE TB_ESCOLA_TURMA_ALUNO (
    ID_ESCOLA_TURMA BIGINT NOT NULL,
    ID_ALUNO BIGINT NOT NULL,
    PRIMARY KEY (ID_ESCOLA_TURMA, ID_ALUNO),
    FOREIGN KEY (ID_ESCOLA_TURMA) REFERENCES TB_ESCOLA_TURMA(ID_ESCOLA_TURMA)
);

-- =====================================================
-- SERVIÇO TURMA
-- =====================================================

-- Drop existing tables and sequences
DROP TABLE IF EXISTS TB_TURMA_ALUNO CASCADE;
DROP TABLE IF EXISTS TB_TURMA CASCADE;
DROP SEQUENCE IF EXISTS SEQ_TURMA;

-- Create sequence
CREATE SEQUENCE SEQ_TURMA START WITH 1 INCREMENT BY 1;

-- Create TB_TURMA table
CREATE TABLE TB_TURMA (
    ID_TURMA BIGINT NOT NULL DEFAULT nextval('SEQ_TURMA'),
    CODIGO VARCHAR(10) NOT NULL UNIQUE,
    NOME VARCHAR(100) NOT NULL,
    ID_PROFESSOR BIGINT,
    CTR_USU_INC BIGINT,
    CTR_DTH_INC TIMESTAMP,
    CTR_NRO_IP_INC VARCHAR(15),
    CTR_USU_ATU BIGINT,
    CTR_DTH_ATU TIMESTAMP,
    CTR_NRO_IP_ATU VARCHAR(15),
    PRIMARY KEY (ID_TURMA)
);

-- Create TB_TURMA_ALUNO table (for ElementCollection)
CREATE TABLE TB_TURMA_ALUNO (
    ID_TURMA BIGINT NOT NULL,
    ID_ALUNO BIGINT NOT NULL,
    PRIMARY KEY (ID_TURMA, ID_ALUNO),
    FOREIGN KEY (ID_TURMA) REFERENCES TB_TURMA(ID_TURMA)
);

-- =====================================================
-- DADOS DE EXEMPLO
-- =====================================================

-- Insert sample data for students
INSERT INTO TB_ALUNO (NOME, MATRICULA, DATA_NASCIMENTO, EMAIL, TELEFONE, CTR_USU_INC, CTR_DTH_INC, CTR_NRO_IP_INC) VALUES
    ('João da Silva', 'ALU001', '2000-01-15', 'joao.silva@email.com', '(51) 99999-0001', 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('Maria da Costa', 'ALU002', '1999-05-20', 'maria.costa@email.com', '(51) 99999-0002', 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('Pedro Santos', 'ALU003', '2001-03-10', 'pedro.santos@email.com', '(51) 99999-0003', 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('Ana Oliveira', 'ALU004', '2000-08-25', 'ana.oliveira@email.com', '(51) 99999-0004', 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('Carlos Ferreira', 'ALU005', '1998-12-05', 'carlos.ferreira@email.com', '(51) 99999-0005', 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('Fernanda Rodrigues', 'ALU006', '2002-07-18', 'fernanda.rodrigues@email.com', '(51) 99999-0006', 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('Gustavo Almeida', 'ALU007', '2001-11-30', 'gustavo.almeida@email.com', '(51) 99999-0007', 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('Helena Pereira', 'ALU008', '1999-09-12', 'helena.pereira@email.com', '(51) 99999-0008', 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('Igor Souza', 'ALU009', '2000-04-22', 'igor.souza@email.com', '(51) 99999-0009', 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('Juliana Lima', 'ALU010', '2001-06-14', 'juliana.lima@email.com', '(51) 99999-0010', 1, CURRENT_TIMESTAMP, '192.168.1.1');

-- Insert sample data for professors
INSERT INTO TB_PROFESSOR (NOME, MATRICULA, EMAIL, ESPECIALIDADE, CTR_USU_INC, CTR_DTH_INC, CTR_NRO_IP_INC) VALUES
    ('Dr. Roberto Silva', 'PROF001', 'roberto.silva@escola.edu.br', 'Matemática', 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('Profa. Mariana Costa', 'PROF002', 'mariana.costa@escola.edu.br', 'Português', 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('Prof. Eduardo Santos', 'PROF003', 'eduardo.santos@escola.edu.br', 'História', 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('Profa. Carla Oliveira', 'PROF004', 'carla.oliveira@escola.edu.br', 'Ciências', 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('Prof. Fernando Alves', 'PROF005', 'fernando.alves@escola.edu.br', 'Geografia', 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('Profa. Luciana Pereira', 'PROF006', 'luciana.pereira@escola.edu.br', 'Inglês', 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('Prof. Marcos Rodrigues', 'PROF007', 'marcos.rodrigues@escola.edu.br', 'Educação Física', 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('Profa. Patrícia Lima', 'PROF008', 'patricia.lima@escola.edu.br', 'Artes', 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('Prof. André Ferreira', 'PROF009', 'andre.ferreira@escola.edu.br', 'Física', 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('Profa. Cristina Souza', 'PROF010', 'cristina.souza@escola.edu.br', 'Química', 1, CURRENT_TIMESTAMP, '192.168.1.1');

-- Insert sample data for schools
INSERT INTO TB_ESCOLA (NOME_ESCOLA, CTR_USU_INC, CTR_DTH_INC, CTR_NRO_IP_INC) VALUES
    ('Escola Estadual Dom Pedro II', 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('Colégio Municipal Santos Dumont', 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('Instituto Educacional Machado de Assis', 1, CURRENT_TIMESTAMP, '192.168.1.1');

-- Insert sample data for school classes
INSERT INTO TB_ESCOLA_TURMA (ID_ESCOLA, NOME_TURMA, PERIODO, ANO, ID_PROFESSOR, CTR_USU_INC, CTR_DTH_INC, CTR_NRO_IP_INC) VALUES
    (1, '1º Ano A', 'Manhã', 2024, 1, 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    (1, '1º Ano B', 'Tarde', 2024, 2, 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    (1, '2º Ano A', 'Manhã', 2024, 3, 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    (2, '3º Ano A', 'Manhã', 2024, 4, 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    (2, '3º Ano B', 'Tarde', 2024, 5, 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    (3, '1º Ano Único', 'Integral', 2024, 6, 1, CURRENT_TIMESTAMP, '192.168.1.1');

-- Insert sample data for classes
INSERT INTO TB_TURMA (CODIGO, NOME, ID_PROFESSOR, CTR_USU_INC, CTR_DTH_INC, CTR_NRO_IP_INC) VALUES
    ('MAT101', 'Matemática Básica I', 1, 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('POR101', 'Português I', 2, 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('HIS101', 'História do Brasil', 3, 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('CIE101', 'Ciências Naturais', 4, 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('GEO101', 'Geografia Geral', 5, 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('ING101', 'Inglês Básico', 6, 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('EDF101', 'Educação Física', 7, 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('ART101', 'Artes Visuais', 8, 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('FIS101', 'Física I', 9, 1, CURRENT_TIMESTAMP, '192.168.1.1'),
    ('QUI101', 'Química I', 10, 1, CURRENT_TIMESTAMP, '192.168.1.1');

-- Insert sample data for student-school-class relationships
INSERT INTO TB_ESCOLA_TURMA_ALUNO (ID_ESCOLA_TURMA, ID_ALUNO) VALUES
    (1, 1), (1, 2), (1, 3),
    (2, 4), (2, 5), (2, 6),
    (3, 7), (3, 8),
    (4, 9), (4, 10),
    (5, 1), (5, 3),
    (6, 2), (6, 4), (6, 6);

-- Insert sample data for student-class relationships
INSERT INTO TB_TURMA_ALUNO (ID_TURMA, ID_ALUNO) VALUES
    (1, 1), (1, 2), (1, 3), (1, 4), (1, 5),
    (2, 1), (2, 3), (2, 5), (2, 7), (2, 9),
    (3, 2), (3, 4), (3, 6), (3, 8), (3, 10),
    (4, 1), (4, 4), (4, 7), (4, 10),
    (5, 2), (5, 5), (5, 8),
    (6, 3), (6, 6), (6, 9),
    (7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 10),
    (8, 2), (8, 4), (8, 6), (8, 8),
    (9, 5), (9, 7), (9, 9),
    (10, 6), (10, 8), (10, 10);