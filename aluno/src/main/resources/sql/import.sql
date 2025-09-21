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

-- Insert sample data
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