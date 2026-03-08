-- Data.sql - Popular banco de dados automaticamente ao startup

-- Inserir Produtos
INSERT INTO products (name, price) VALUES ('Laptop Dell XPS 13', 1299.99) ON CONFLICT DO NOTHING;
INSERT INTO products (name, price) VALUES ('Laptop MacBook Pro 14', 1999.99) ON CONFLICT DO NOTHING;
INSERT INTO products (name, price) VALUES ('Monitor LG UltraWide 34', 599.99) ON CONFLICT DO NOTHING;
INSERT INTO products (name, price) VALUES ('Teclado Mecânico RGB', 199.99) ON CONFLICT DO NOTHING;
INSERT INTO products (name, price) VALUES ('Mouse Gamer Logitech', 79.99) ON CONFLICT DO NOTHING;
INSERT INTO products (name, price) VALUES ('Webcam 4K', 149.99) ON CONFLICT DO NOTHING;
INSERT INTO products (name, price) VALUES ('Headset Wireless Sony', 349.99) ON CONFLICT DO NOTHING;
INSERT INTO products (name, price) VALUES ('SSD NVMe 1TB', 129.99) ON CONFLICT DO NOTHING;
INSERT INTO products (name, price) VALUES ('Memória RAM 16GB', 89.99) ON CONFLICT DO NOTHING;
INSERT INTO products (name, price) VALUES ('Processador Intel i7', 449.99) ON CONFLICT DO NOTHING;
