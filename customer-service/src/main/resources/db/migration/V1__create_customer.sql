CREATE TABLE customer_record
(
    id UUID PRIMARY KEY,

    first_name VARCHAR(100) NOT NULL,

    last_name VARCHAR(100) NOT NULL,

    email VARCHAR(255) NOT NULL UNIQUE,

    phone VARCHAR(20) UNIQUE,

    address VARCHAR(255),

    pan VARCHAR(20),

    date_of_birth DATE,

    status VARCHAR(20) NOT NULL,

    version INTEGER,

    created_at TIMESTAMP,

    updated_at TIMESTAMP
);