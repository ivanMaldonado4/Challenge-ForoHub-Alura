CREATE TABLE usuarios(
    id BIGSERIAL PRIMARY KEY,
    login VARCHAR(100) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL,    -- <-- agregada
    password VARCHAR(255) NOT NULL
);