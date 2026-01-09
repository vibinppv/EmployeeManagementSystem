CREATE TABLE IF NOT EXISTS employeelist (
    id UUID PRIMARY KEY,
    emp_code VARCHAR(50) UNIQUE,
    name VARCHAR(255),
    email VARCHAR(255) UNIQUE NOT NULL,
    department VARCHAR(100),
    salary DOUBLE PRECISION
    );
