-- CREATE DATABASE koda_technical_test;
--
-- CREATE TABLE customers(
--     id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
--     name VARCHAR(100) NOT NULL
-- );

-- INSERT INTO customers(name) VALUES ('Ana'), ('Budi'), ('Citra'),
--                                    ('Dimas'),('Eka'), ('Fajar');

-- CREATE TABLE products(
--      id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
--      name VARCHAR(100) NOT NULL,
--      category VARCHAR(100) NOT NULL,
--      price BIGINT NOT NULL CHECK (price >= 0)
-- );

-- INSERT INTO products (name, category, price) VALUES ('Keyboard', 'Accessories', 300000),
--      ('Mouse', 'Accessories', 150000), ('Headset', 'Accessories', 450000),
--      ('Monitor', 'Electronics', 1500000), ('Webcam', 'Electronics', 500000),
--      ('Laptop', 'Electronics', 7000000), ('USB Cable', 'Accessories', 50000);

-- CREATE TABLE orders(
--    id BIGINT  GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
--    customer_id BIGINT NOT NULL,
--    status VARCHAR(20) NOT NULL DEFAULT( 'COMPLETED', 'CANCELLED', 'PENDING' )
-- );

-- INSERT INTO orders (customer_id, status) VALUES (1, 'COMPLETED'),
--                                                     (1, 'COMPLETED'), ( 2, 'COMPLETED'),
--                                                     (3, 'CANCELLED'), ( 2, 'COMPLETED'),
--                                                     (5, 'PENDING'), (6, 'COMPLETED');


-- CREATE TABLE order_items(
--     order_id BIGINT PRIMARY KEY,
--     product_id BIGINT NOT NULL,
--     quantity INT NOT NULL CHECK(quantity > 0),
--     unit_price BIGINT NOT NULL CHECK(unit_price > 0),
--
--     constraint orders_items_order_fk foreign key (order_id) references public.orders ("id"),
--     constraint orders_items_product_fk foreign key (product_id) references public.products ("id")
-- );

-- INSERT INTO order_items (order_id, product_id, quantity, unit_price) VALUES (1, 1, 1, 300000),
--         (1, 2, 2, 150000), (2, 4, 1, 1500000),
--         (3, 3, 2, 450000),(3, 5, 1, 500000),
--         (4, 4, 2, 1500000),(5, 2, 2, 150000),
--         (6, 6, 1, 7000000),(7, 7, 2, 50000);