SELECT setval('categories_id_seq', coalesce((SELECT max(id) FROM categories), 1), (SELECT max(id) FROM categories) IS NOT NULL);
SELECT setval('users_id_seq', coalesce((SELECT max(id) FROM users), 1), (SELECT max(id) FROM users) IS NOT NULL);
SELECT setval('tokens_id_seq', coalesce((SELECT max(id) FROM tokens), 1), (SELECT max(id) FROM tokens) IS NOT NULL);
SELECT setval('products_id_seq', coalesce((SELECT max(id) FROM products), 1), (SELECT max(id) FROM products) IS NOT NULL);
SELECT setval('product_images_id_seq', coalesce((SELECT max(id) FROM product_images), 1), (SELECT max(id) FROM product_images) IS NOT NULL);
SELECT setval('orders_id_seq', coalesce((SELECT max(id) FROM orders), 1), (SELECT max(id) FROM orders) IS NOT NULL);
SELECT setval('order_details_id_seq', coalesce((SELECT max(id) FROM order_details), 1), (SELECT max(id) FROM order_details) IS NOT NULL);
SELECT setval('favorites_id_seq', coalesce((SELECT max(id) FROM favorites), 1), (SELECT max(id) FROM favorites) IS NOT NULL);
