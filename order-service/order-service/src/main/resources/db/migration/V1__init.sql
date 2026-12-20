 CREATE TABLE tb_orders (
     id BIGINT(20) NOT NULL AUTO_INCREMENT, PRIMARY KEY (id),
     order_number VARCHAR(255) DEFAULT NULL,
     sku_code VARCHAR(255),
     price DECIMAL(19, 2),
     quantity INT(11),
     customer_id BIGINT NOT NULL,
     order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
     status VARCHAR(50) NOT NULL
 );