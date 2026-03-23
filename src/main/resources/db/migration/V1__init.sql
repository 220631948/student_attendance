CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS refresh_tokens (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    token VARCHAR(255) UNIQUE NOT NULL,
    user_id BIGINT,
    expires_at DATETIME NOT NULL,
    CONSTRAINT fk_refresh_token_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS scholar (
    cemis_number VARCHAR(20) PRIMARY KEY,
    first_name VARCHAR(255),
    last_name VARCHAR(255),
    grade VARCHAR(255),
    email VARCHAR(255),
    photo LONGBLOB
);

CREATE TABLE IF NOT EXISTS attendance (
    attendance_id VARCHAR(50) PRIMARY KEY,
    scholar_cemis_number VARCHAR(20),
    attendance_date DATE,
    time TIME,
    reason VARCHAR(255),
    status VARCHAR(255),
    CONSTRAINT fk_attendance_scholar FOREIGN KEY (scholar_cemis_number) REFERENCES scholar(cemis_number) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS module (
    module_code VARCHAR(255) PRIMARY KEY,
    module_name VARCHAR(255),
    description VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS detention (
    id VARCHAR(255) PRIMARY KEY,
    scholar_cemis_number VARCHAR(20),
    reason VARCHAR(255),
    date DATE,
    completed BOOLEAN,
    CONSTRAINT fk_detention_scholar FOREIGN KEY (scholar_cemis_number) REFERENCES scholar(cemis_number) ON DELETE CASCADE
);
