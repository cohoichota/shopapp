import os
import re

directory = "/Users/macbook/Documents/project/personal project/learning spring/ShopApp/src/main/resources/db/migration"

for filename in os.listdir(directory):
    if filename.endswith(".sql"):
        filepath = os.path.join(directory, filename)
        with open(filepath, "r") as f:
            content = f.read()

        # Replace SERIAL with BIGSERIAL
        content = re.sub(r'\bSERIAL\b', 'BIGSERIAL', content)
        
        # Replace specific INT with BIGINT
        content = re.sub(r'id INT PRIMARY KEY', 'id BIGINT PRIMARY KEY', content)
        content = re.sub(r'\buser_id\s+[Ii][Nn][Tt]\b', 'user_id BIGINT', content)
        content = re.sub(r'\brole_id\s+[Ii][Nn][Tt]\b', 'role_id BIGINT', content)
        content = re.sub(r'\bcategory_id\s+[Ii][Nn][Tt]\b', 'category_id BIGINT', content)
        content = re.sub(r'\bproduct_id\s+[Ii][Nn][Tt]\b', 'product_id BIGINT', content)
        content = re.sub(r'\border_id\s+[Ii][Nn][Tt]\b', 'order_id BIGINT', content)
        content = re.sub(r'\bcoupon_id\s+[Ii][Nn][Tt]\b', 'coupon_id BIGINT', content)

        with open(filepath, "w") as f:
            f.write(content)
