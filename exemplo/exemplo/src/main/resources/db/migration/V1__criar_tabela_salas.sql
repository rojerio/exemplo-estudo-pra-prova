CREATE TABLE salas (
    id          BIGSERIAL PRIMARY KEY,
    nome        VARCHAR(100) NOT NULL,
    localizacao VARCHAR(150) NOT NULL,
    capacidade  INTEGER      NOT NULL CHECK (capacidade > 0),
    ativa       BOOLEAN      NOT NULL DEFAULT TRUE
);