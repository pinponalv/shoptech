--Permisos
INSERT IGNORE INTO permissions (id, permission_name) VALUES (1, 'CREATE');
INSERT IGNORE INTO permissions (id, permission_name) VALUES (2, 'READ');
INSERT IGNORE INTO permissions (id, permission_name) VALUES (3, 'UPDATE');
INSERT IGNORE INTO permissions (id, permission_name) VALUES (4, 'DELETE');

--Crear roles
INSERT IGNORE INTO roles (id, role) VALUES (1, 'ADMIN');
INSERT IGNORE INTO roles (id, role) VALUES (2, 'CONTENT_MANAGER');
INSERT IGNORE INTO roles (id, role) VALUES  (3, 'USER');

--asigno permisos a roles
INSERT IGNORE INTO roles_permission (role_id, permission_id) VALUES (1, 1);
INSERT IGNORE INTO roles_permission (role_id, permission_id) VALUES (1, 2);
INSERT IGNORE INTO roles_permission (role_id, permission_id) VALUES (1, 3);
INSERT IGNORE INTO roles_permission (role_id, permission_id) VALUES (1, 4);
INSERT IGNORE INTO roles_permission (role_id, permission_id) VALUES (2, 1);
INSERT IGNORE INTO roles_permission (role_id, permission_id) VALUES (2, 2);
INSERT IGNORE INTO roles_permission (role_id, permission_id) VALUES (2, 3);
INSERT IGNORE INTO roles_permission (role_id, permission_id) VALUES (2, 4);
INSERT IGNORE INTO roles_permission (role_id, permission_id) VALUES (3, 2);

--creo un usuario por defecto (password admin123 encriptiado con bcrypt)
INSERT IGNORE INTO users (id, name, last_name, number_phone, email, password, created_at, enabled, account_non_expired, account_non_locked, credentials_non_expired)
VALUES (1, "oscar", "cervantes", "6634054871", "oscarcervantes@gmail.com", "$2a$12$fAyl/fnzYBCVlNPKrhDUw.6a/ZlmHWvkewfQS7CCHSmiykPLFQzIq", NOW(), true, true, true, true);

--asigno rol admin a mi usuario
INSERT IGNORE INTO user_roles (user_id, role_id) VALUES(1, 1);

-- categorias
INSERT IGNORE INTO categorys (id, name) VALUES (1, 'Monitores');
INSERT IGNORE INTO categorys (id, name) VALUES (2, 'Procesadores');
INSERT IGNORE INTO categorys (id, name) VALUES (3, 'Tarjetas graficas');
INSERT IGNORE INTO categorys (id, name) VALUES (4, 'Laptops');
INSERT IGNORE INTO categorys (id, name) VALUES (5, 'Almacenamiento');
INSERT IGNORE INTO categorys (id, name) VALUES (6, 'Memorias RAM');
INSERT IGNORE INTO categorys (id, name) VALUES (7, 'Tarjetas madre');
INSERT IGNORE INTO categorys (id, name) VALUES (8, 'Fuentes de poder');
INSERT IGNORE INTO categorys (id, name) VALUES (9, 'Perifericos');

-- productos (las imagenes son de relleno, cambiarlas por las de cloudinary)
INSERT IGNORE INTO products (id, name, description, price, sku, available, stock, created_at, product_image_url) VALUES
(1, 'Monitor LG UltraGear 27GP850', '27 pulgadas, QHD, Nano IPS, 165Hz', 6999.00, 'MON-LG-27GP850', true, 15, NOW(), 'https://placehold.co/600x600?text=Monitor+LG'),
(2, 'Monitor Samsung Odyssey G5 32', '32 pulgadas, QHD, curvo, 144Hz', 6499.00, 'MON-SAM-G5-32', true, 10, NOW(), 'https://placehold.co/600x600?text=Odyssey+G5'),
(3, 'Procesador AMD Ryzen 5 7600X', '6 nucleos, 12 hilos, socket AM5', 4299.00, 'CPU-AMD-7600X', true, 25, NOW(), 'https://placehold.co/600x600?text=Ryzen+5'),
(4, 'Procesador AMD Ryzen 7 7800X3D', '8 nucleos, 16 hilos, 3D V-Cache, socket AM5', 8499.00, 'CPU-AMD-7800X3D', true, 12, NOW(), 'https://placehold.co/600x600?text=Ryzen+7'),
(5, 'Procesador Intel Core i5-14600K', '14 nucleos, 20 hilos, socket LGA1700', 5799.00, 'CPU-INT-14600K', true, 18, NOW(), 'https://placehold.co/600x600?text=Core+i5'),
(6, 'Tarjeta grafica RTX 4060 8GB', 'NVIDIA GeForce RTX 4060, 8GB GDDR6', 6499.00, 'GPU-NV-4060', true, 20, NOW(), 'https://placehold.co/600x600?text=RTX+4060'),
(7, 'Tarjeta grafica RTX 4070 Super 12GB', 'NVIDIA GeForce RTX 4070 Super, 12GB GDDR6X', 13499.00, 'GPU-NV-4070S', true, 8, NOW(), 'https://placehold.co/600x600?text=RTX+4070'),
(8, 'Tarjeta grafica RX 7800 XT 16GB', 'AMD Radeon RX 7800 XT, 16GB GDDR6', 10999.00, 'GPU-AMD-7800XT', true, 9, NOW(), 'https://placehold.co/600x600?text=RX+7800+XT'),
(9, 'Laptop ASUS TUF Gaming A15', '15.6 pulgadas, Ryzen 7, RTX 4060, 16GB RAM, SSD 512GB', 22999.00, 'LAP-ASUS-A15', true, 7, NOW(), 'https://placehold.co/600x600?text=ASUS+TUF'),
(10, 'Laptop Lenovo IdeaPad Slim 3', '15.6 pulgadas, Core i5, 8GB RAM, SSD 512GB', 11499.00, 'LAP-LEN-SLIM3', true, 14, NOW(), 'https://placehold.co/600x600?text=IdeaPad'),
(11, 'SSD Samsung 990 Pro 1TB', 'NVMe M.2 PCIe 4.0', 2299.00, 'SSD-SAM-990P-1TB', true, 30, NOW(), 'https://placehold.co/600x600?text=990+Pro'),
(12, 'SSD Kingston NV2 500GB', 'NVMe M.2 PCIe 4.0', 799.00, 'SSD-KIN-NV2-500', true, 40, NOW(), 'https://placehold.co/600x600?text=NV2'),
(13, 'Disco duro Seagate BarraCuda 2TB', 'HDD 3.5 pulgadas, 7200 RPM, SATA', 1299.00, 'HDD-SEA-2TB', true, 22, NOW(), 'https://placehold.co/600x600?text=BarraCuda'),
(14, 'Memoria Corsair Vengeance 32GB', 'Kit 2x16GB DDR5 6000MHz', 2499.00, 'RAM-COR-32-DDR5', true, 25, NOW(), 'https://placehold.co/600x600?text=Vengeance'),
(15, 'Memoria Kingston Fury Beast 16GB', 'Kit 2x8GB DDR4 3200MHz', 999.00, 'RAM-KIN-16-DDR4', true, 35, NOW(), 'https://placehold.co/600x600?text=Fury+Beast'),
(16, 'Tarjeta madre MSI B650 Tomahawk WiFi', 'ATX, socket AM5, DDR5', 4599.00, 'MB-MSI-B650', true, 11, NOW(), 'https://placehold.co/600x600?text=B650'),
(17, 'Tarjeta madre Gigabyte B760M DS3H', 'Micro ATX, socket LGA1700, DDR4', 2399.00, 'MB-GIG-B760M', true, 13, NOW(), 'https://placehold.co/600x600?text=B760M'),
(18, 'Fuente Corsair RM750e 750W', '80 Plus Gold, modular', 2199.00, 'PSU-COR-RM750E', true, 16, NOW(), 'https://placehold.co/600x600?text=RM750e'),
(19, 'Teclado Redragon Kumara K552', 'Mecanico, TKL, retroiluminado', 699.00, 'PER-RED-K552', true, 50, NOW(), 'https://placehold.co/600x600?text=Kumara'),
(20, 'Mouse Logitech G502 Hero', 'Gamer, 25600 DPI, alambrico', 899.00, 'PER-LOG-G502', true, 45, NOW(), 'https://placehold.co/600x600?text=G502');

-- relacion entre productos y categorias
INSERT IGNORE INTO products_categorys (product_id, category_id) VALUES
(1, 1), (2, 1),
(3, 2), (4, 2), (5, 2),
(6, 3), (7, 3), (8, 3),
(9, 4), (10, 4),
(11, 5), (12, 5), (13, 5),
(14, 6), (15, 6),
(16, 7), (17, 7),
(18, 8),
(19, 9), (20, 9);





