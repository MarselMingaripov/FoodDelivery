CREATE TABLE restaurant (
                            id BIGSERIAL PRIMARY KEY,
                            name VARCHAR(255) NOT NULL,
                            address VARCHAR(255),
                            phone VARCHAR(50)
);

CREATE TABLE menu_item (
                           id BIGSERIAL PRIMARY KEY,
                           name VARCHAR(255) NOT NULL,
                           price NUMERIC(10, 2) NOT NULL,
                           restaurant_id BIGINT NOT NULL,
                           CONSTRAINT fk_restaurant FOREIGN KEY (restaurant_id) REFERENCES restaurant(id) ON DELETE CASCADE
);
