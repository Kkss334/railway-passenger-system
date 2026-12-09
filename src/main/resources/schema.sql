CREATE TABLE IF NOT EXISTS ROUTES (
    id BIGINT PRIMARY KEY,
    train_number VARCHAR(20) NOT NULL,
    departure_station VARCHAR(100) NOT NULL,
    arrival_station VARCHAR(100) NOT NULL,
    ticket_price DECIMAL(10, 2) NOT NULL
);
