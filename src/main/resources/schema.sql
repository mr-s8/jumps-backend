CREATE TABLE jumps (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    jump_number INT NOT NULL UNIQUE CHECK (jump_number > 0),
    exit_altitude INT NOT NULL CHECK (exit_altitude > 0),
    freefall_time INT NOT NULL CHECK (freefall_time >= 0),
    location VARCHAR(255) NOT NULL,
    aircraft VARCHAR(255),
    jump_date DATE NOT NULL,
    notes TEXT
);

CREATE INDEX idx_jump_date ON jumps(jump_date);