-- Sample data for testing (optional - can be removed in production)

-- Insert sample suppliers
INSERT INTO suppliers (name, contact_info, email, phone, average_lead_time_days) VALUES
('Tech Supplies Inc', '123 Tech Street, Silicon Valley, CA', 'contact@techsupplies.com', '+1-555-0101', 7),
('Global Electronics', '456 Electronics Blvd, Austin, TX', 'sales@globalelectronics.com', '+1-555-0102', 10),
('Quick Parts Ltd', '789 Parts Avenue, Seattle, WA', 'info@quickparts.com', '+1-555-0103', 5)
ON CONFLICT DO NOTHING;

-- Insert sample products
INSERT INTO products (sku, name, description, unit_price, current_stock, reorder_point, safety_stock, lead_time_days) VALUES
('PROD-001', 'Widget A', 'High-quality widget for industrial use', 29.99, 150, 50, 20, 7),
('PROD-002', 'Gadget B', 'Electronic gadget with advanced features', 149.99, 75, 30, 15, 10),
('PROD-003', 'Component C', 'Essential component for manufacturing', 9.99, 200, 80, 30, 5),
('PROD-004', 'Tool D', 'Professional-grade tool', 79.99, 45, 20, 10, 7),
('PROD-005', 'Part E', 'Replacement part for various models', 19.99, 100, 40, 15, 5)
ON CONFLICT (sku) DO NOTHING;

-- Insert sample reorder configurations
INSERT INTO reorder_configurations (product_id, moving_average_days, safety_stock_multiplier, min_order_quantity, max_order_quantity)
SELECT id, 30, 1.5, 10, 500 FROM products WHERE sku = 'PROD-001'
UNION ALL
SELECT id, 30, 1.5, 5, 200 FROM products WHERE sku = 'PROD-002'
UNION ALL
SELECT id, 30, 1.5, 20, 1000 FROM products WHERE sku = 'PROD-003'
UNION ALL
SELECT id, 30, 1.5, 5, 100 FROM products WHERE sku = 'PROD-004'
UNION ALL
SELECT id, 30, 1.5, 10, 300 FROM products WHERE sku = 'PROD-005'
ON CONFLICT (product_id) DO NOTHING;

-- Insert sample sales data (last 30 days)
INSERT INTO sales_data (product_id, sale_date, quantity_sold)
SELECT
    p.id,
    CURRENT_DATE - (generate_series(1, 30) || ' days')::interval,
    (random() * 20 + 5)::integer
FROM products p
WHERE p.sku IN ('PROD-001', 'PROD-002', 'PROD-003', 'PROD-004', 'PROD-005')
ON CONFLICT DO NOTHING;

-- Insert sample inventory movements
INSERT INTO inventory_movements (product_id, movement_type, quantity, timestamp, reference_number, notes)
SELECT id, 'IN', 100, CURRENT_TIMESTAMP - interval '10 days', 'REF-001', 'Initial stock receipt'
FROM products WHERE sku = 'PROD-001'
UNION ALL
SELECT id, 'OUT', 25, CURRENT_TIMESTAMP - interval '5 days', 'REF-002', 'Sales order fulfillment'
FROM products WHERE sku = 'PROD-001'
UNION ALL
SELECT id, 'IN', 50, CURRENT_TIMESTAMP - interval '8 days', 'REF-003', 'Stock replenishment'
FROM products WHERE sku = 'PROD-002'
ON CONFLICT DO NOTHING;
