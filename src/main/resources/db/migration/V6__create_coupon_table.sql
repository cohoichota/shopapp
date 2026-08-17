CREATE TABLE IF NOT EXISTS coupons (
  id BIGSERIAL PRIMARY KEY,
  code VARCHAR(50) NOT NULL,
  active BOOLEAN NOT NULL DEFAULT true
);

ALTER TABLE orders ADD COLUMN coupon_id BIGINT;
ALTER TABLE orders ADD CONSTRAINT fk_orders_coupon FOREIGN KEY (coupon_id) REFERENCES coupons(id);

ALTER TABLE order_details ADD COLUMN coupon_id BIGINT;
ALTER TABLE order_details ADD CONSTRAINT fk_order_details_coupon FOREIGN KEY (coupon_id) REFERENCES coupons(id);

CREATE TABLE IF NOT EXISTS coupon_conditions (
  id BIGSERIAL PRIMARY KEY,
  coupon_id BIGINT NOT NULL,
  attribute VARCHAR(255) NOT NULL,
  operator VARCHAR(10) NOT NULL,
  value VARCHAR(255) NOT NULL,
  discount_amount DECIMAL(5, 2) NOT NULL,
  FOREIGN KEY (coupon_id) REFERENCES coupons(id)
);
