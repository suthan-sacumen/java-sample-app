-- Initial data for microservice
-- This script is executed automatically by Spring Boot if spring.sql.init.mode=always

INSERT INTO users (id, username, email, created_at) VALUES
(1, 'john_doe', 'john.doe@example.com', CURRENT_TIMESTAMP),
(2, 'jane_smith', 'jane.smith@example.com', CURRENT_TIMESTAMP);

INSERT INTO products (id, name, price, stock) VALUES
(1, 'Widget', 19.99, 100),
(2, 'Gadget', 29.99, 50);