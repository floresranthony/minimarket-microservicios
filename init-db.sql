-- Script de inicialización de base de datos Minimarket
-- Se ejecuta automáticamente al levantar el contenedor MySQL

CREATE DATABASE IF NOT EXISTS db_clientes CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS db_productos CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS db_ventas CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- Otorgar permisos al usuario minimarket sobre los 3 schemas
GRANT ALL PRIVILEGES ON db_clientes.* TO 'minimarket'@'%';
GRANT ALL PRIVILEGES ON db_productos.* TO 'minimarket'@'%';
GRANT ALL PRIVILEGES ON db_ventas.* TO 'minimarket'@'%';

FLUSH PRIVILEGES;
