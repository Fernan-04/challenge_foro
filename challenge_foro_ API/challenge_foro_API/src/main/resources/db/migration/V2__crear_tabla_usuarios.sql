CREATE TABLE IF NOT EXISTS usuarios (
                                        id    BIGINT AUTO_INCREMENT PRIMARY KEY,
                                        login VARCHAR(100) NOT NULL UNIQUE,
    clave VARCHAR(255) NOT NULL
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- login: admin@foro.com / clave: 123456
INSERT INTO usuarios (login, clave)
VALUES ('admin@foro.com', '$2a$10$Y50UaMFOxteibQEYLrwuHeehHYfcoafCopUazP12.rqB41bsolF5.');