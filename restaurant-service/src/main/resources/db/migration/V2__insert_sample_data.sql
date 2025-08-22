INSERT INTO restaurant (name, address, phone)
VALUES
    ('Pizza House', '123 Main St', '+1-555-1111'),
    ('Sushi World', '45 Tokyo Ave', '+1-555-2222'),
    ('Burger Town', '78 King Road', '+1-555-3333');

INSERT INTO menu_item (name, price, restaurant_id)
VALUES
    ('Margherita Pizza', 8.99, 1),
    ('Pepperoni Pizza', 10.49, 1),
    ('Four Cheese Pizza', 11.99, 1);

INSERT INTO menu_item (name, price, restaurant_id)
VALUES
    ('Salmon Roll', 6.50, 2),
    ('Tuna Sashimi', 9.99, 2),
    ('California Roll', 7.25, 2);

INSERT INTO menu_item (name, price, restaurant_id)
VALUES
    ('Classic Burger', 5.99, 3),
    ('Cheeseburger', 6.49, 3),
    ('Double Bacon Burger', 8.99, 3);

