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

-- Insert sample data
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