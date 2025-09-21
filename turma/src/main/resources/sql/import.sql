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