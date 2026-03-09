CREATE TABLE IF NOT EXISTS topicos (
                                       id             BIGINT AUTO_INCREMENT PRIMARY KEY,
                                       titulo         VARCHAR(200)  NOT NULL,
    mensaje        TEXT          NOT NULL,
    fecha_creacion DATETIME      NOT NULL,
    status         VARCHAR(30)   NOT NULL DEFAULT 'NO_RESPONDIDO',
    autor          VARCHAR(100)  NOT NULL,
    curso          VARCHAR(100)  NOT NULL,
    activo         TINYINT(1)    NOT NULL DEFAULT 1,
    UNIQUE KEY uk_titulo_mensaje (titulo(100), mensaje(200))
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;