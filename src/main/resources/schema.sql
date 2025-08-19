-- Schema initialization for H2
-- Creates household_account_book table if it does not exist

CREATE TABLE IF NOT EXISTS household_account_book (
    id INT AUTO_INCREMENT PRIMARY KEY,
    targetAt DATE NOT NULL,
    category VARCHAR(255) NOT NULL,
    price INT NOT NULL,
    "case" VARCHAR(255) NOT NULL,
    create_at TIMESTAMP WITH TIME ZONE NOT NULL,
    update_at TIMESTAMP WITH TIME ZONE NOT NULL
);
