ALTER TABLE tokens ADD COLUMN refresh_token VARCHAR(255) DEFAULT '';
ALTER TABLE tokens ADD COLUMN refresh_expiration_date TIMESTAMP;
