CREATE TABLE customer_orders (
 id BIGSERIAL PRIMARY KEY, client_reference UUID NOT NULL UNIQUE,
 customer_name VARCHAR(120) NOT NULL, phone VARCHAR(16) NOT NULL,
 fulfillment_method VARCHAR(30) NOT NULL, delivery_address VARCHAR(500),
 items_total NUMERIC(12,2) NOT NULL, delivery_fee NUMERIC(12,2) NOT NULL,
 total_amount NUMERIC(12,2) NOT NULL, created_at TIMESTAMPTZ NOT NULL
);
CREATE TABLE order_items (
 id BIGSERIAL PRIMARY KEY, order_id BIGINT NOT NULL REFERENCES customer_orders(id) ON DELETE CASCADE,
 product_name VARCHAR(100) NOT NULL, quantity NUMERIC(10,2) NOT NULL,
 unit VARCHAR(10) NOT NULL, unit_price NUMERIC(10,2) NOT NULL, line_total NUMERIC(12,2) NOT NULL
);
CREATE INDEX customer_orders_created_at_idx ON customer_orders (created_at DESC);