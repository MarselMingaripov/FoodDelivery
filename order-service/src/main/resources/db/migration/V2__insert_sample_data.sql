INSERT INTO orders (user_id, restaurant_id, status)
VALUES
    (1, 1, 'CREATED'),
    (2, 2, 'PAID');

INSERT INTO order_item (order_id, menu_item_id, quantity, price)
VALUES
    (1, 1, 2, 8.99),
    (1, 2, 1, 10.49),
    (2, 4, 3, 6.50);
