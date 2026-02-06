-- V2__Insert_sample_customers.sql
-- Flyway migration script to insert sample customer data

INSERT INTO customers (fruit_name, vegetable_name) VALUES
    ('GRAPES', 'CARROT'),
    ('GUAVA', 'POTATO'),
    ('GRAPES', 'POTATO'),
    ('GUAVA', 'CARROT'),
    ('GRAPES', NULL),
    ('GUAVA', NULL);

-- Add a comment about the seed data
--COMMENT ON TABLE customers IS CONCAT('Stores customer preferences for fruits and vegetables. Initial data seeded on ', CURRENT_DATE);
COMMENT ON TABLE customers IS 'Stores customer preferences for fruits and vegetables. Initial data seeded on ';
