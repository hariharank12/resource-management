-- V1__Create_customers_table.sql
-- Flyway migration script to create the customers table

CREATE TABLE IF NOT EXISTS customers (
    id BIGSERIAL PRIMARY KEY,
    fruit_name VARCHAR(50) NOT NULL,
    vegetable_name VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Add indexes for better query performance
CREATE INDEX idx_fruit_name ON customers(fruit_name);
CREATE INDEX idx_vegetable_name ON customers(vegetable_name);

-- Add comments to document the table
COMMENT ON TABLE customers IS 'Stores customer preferences for fruits and vegetables';
COMMENT ON COLUMN customers.fruit_name IS 'Customer preferred fruit (GRAPES or GUAVA)';
COMMENT ON COLUMN customers.vegetable_name IS 'Customer preferred vegetable (CARROT or POTATO)';
