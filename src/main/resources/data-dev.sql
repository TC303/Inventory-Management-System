-- Sample data for H2 database (development/testing)

-- Insert sample suppliers
INSERT INTO suppliers (name, contact_info, email, phone, average_lead_time_days) VALUES
('Tech Supplies Inc', '123 Tech Street, Silicon Valley, CA', 'contact@techsupplies.com', '+1-555-0101', 7),
('Global Electronics', '456 Electronics Blvd, Austin, TX', 'sales@globalelectronics.com', '+1-555-0102', 10),
('Quick Parts Ltd', '789 Parts Avenue, Seattle, WA', 'info@quickparts.com', '+1-555-0103', 5);

-- Insert sample products
INSERT INTO products (sku, name, description, unit_price, current_stock, reorder_point, safety_stock, lead_time_days) VALUES
('PROD-001', 'Widget A', 'High-quality widget for industrial use', 29.99, 150, 50, 20, 7),
('PROD-002', 'Gadget B', 'Electronic gadget with advanced features', 149.99, 75, 30, 15, 10),
('PROD-003', 'Component C', 'Essential component for manufacturing', 9.99, 200, 80, 30, 5),
('PROD-004', 'Tool D', 'Professional-grade tool', 79.99, 45, 20, 10, 7),
('PROD-005', 'Part E', 'Replacement part for various models', 19.99, 100, 40, 15, 5);

-- Insert sample reorder configurations
INSERT INTO reorder_configurations (product_id, moving_average_days, safety_stock_multiplier, min_order_quantity, max_order_quantity) VALUES
(1, 30, 1.5, 10, 500),
(2, 30, 1.5, 5, 200),
(3, 30, 1.5, 20, 1000),
(4, 30, 1.5, 5, 100),
(5, 30, 1.5, 10, 300);

-- Insert sample inventory movements
INSERT INTO inventory_movements (product_id, movement_type, quantity, timestamp, reference_number, notes) VALUES
(1, 'IN', 100, CURRENT_TIMESTAMP, 'REF-001', 'Initial stock receipt'),
(1, 'OUT', 25, CURRENT_TIMESTAMP, 'REF-002', 'Sales order fulfillment'),
(2, 'IN', 50, CURRENT_TIMESTAMP, 'REF-003', 'Stock replenishment');

-- Insert sample sales data (simplified for H2)
INSERT INTO sales_data (product_id, sale_date, quantity_sold) VALUES
(1, CURRENT_DATE - 1, 15),
(1, CURRENT_DATE - 2, 12),
(1, CURRENT_DATE - 3, 18),
(2, CURRENT_DATE - 1, 8),
(2, CURRENT_DATE - 2, 10),
(3, CURRENT_DATE - 1, 25),
(3, CURRENT_DATE - 2, 22),
(4, CURRENT_DATE - 1, 5),
(5, CURRENT_DATE - 1, 12);
