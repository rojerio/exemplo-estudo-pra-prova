CREATE TABLE reservas (
                          id                       BIGSERIAL    PRIMARY KEY,
                          responsavel              VARCHAR(150) NOT NULL,
                          email_responsavel        VARCHAR(150) NOT NULL,
                          quantidade_participantes INTEGER      NOT NULL CHECK (quantidade_participantes > 0),
                          data_hora_inicio         TIMESTAMP    NOT NULL,
                          data_hora_fim            TIMESTAMP    NOT NULL,
                          finalidade               VARCHAR(255) NOT NULL,
                          status                   VARCHAR(20)  NOT NULL,
                          sala_id                  BIGINT       NOT NULL,

    -- a "ligação" com a tabela salas (chave estrangeira)
                          CONSTRAINT fk_reservas_sala FOREIGN KEY (sala_id) REFERENCES salas (id),

    -- só aceita os 3 status do enunciado
                          CONSTRAINT ck_reservas_status CHECK (status IN ('AGENDADA', 'CANCELADA', 'CONCLUIDA'))
);