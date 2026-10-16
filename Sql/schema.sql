CREATE TABLE empresa (
    id_empresa bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    cnpj VARCHAR(14) NOT NULL UNIQUE,
    telefone VARCHAR(15) NOT NULL,
    email VARCHAR(50) UNIQUE,
    endereco VARCHAR(50) NOT NULL,
    regiao VARCHAR(30) NOT NULL CONSTRAINT ck_regiao
       CHECK (regiao IN ('Sertão', 'Agreste', 'Zona da Mata', 'Região Metropolitana')),
    tipo_empresa VARCHAR(20) NOT NULL CONSTRAINT ck_tipo_empresa
       CHECK (tipo_empresa IN ('Estadual', 'Privada', 'Cooperativa')),
    captado DECIMAL(14,2) NOT NULL DEFAULT 0 CONSTRAINT ck_captado_positivo
       CHECK (captado >= 0),
    reservado DECIMAL(14,2) NOT NULL DEFAULT 0 CONSTRAINT ck_reservado_positivo
       CHECK (reservado >= 0),
    distribuido DECIMAL(14,2) NOT NULL DEFAULT 0 CONSTRAINT ck_distribuido_positivo
       CHECK (distribuido >= 0)
);