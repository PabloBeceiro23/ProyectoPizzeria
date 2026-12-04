-- ============================================================
--  BELLA PIZZA - Script de creación de la base de datos
--  Compatible con MySQL 5.7 / 8.x
-- ============================================================

CREATE DATABASE IF NOT EXISTS bella_pizza
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE bella_pizza;

-- Se borran las tablas (en orden por las claves foráneas) para poder
-- ejecutar el script tantas veces como se quiera
DROP TABLE IF EXISTS pedidos;
DROP TABLE IF EXISTS pizzas;
DROP TABLE IF EXISTS usuarios;

-- ============================================================
--  TABLA usuarios
-- ============================================================
CREATE TABLE usuarios (
    id        INT          NOT NULL AUTO_INCREMENT,
    nombre    VARCHAR(100) NOT NULL,                 -- Nombre y apellidos
    usuario   VARCHAR(50)  NOT NULL,                 -- Nombre de usuario
    email     VARCHAR(100) NOT NULL,
    password  VARCHAR(255) NOT NULL,
    tipo      VARCHAR(20)  NOT NULL DEFAULT 'cliente',   -- 'propietario' o 'cliente'
    activo    BOOLEAN      NOT NULL DEFAULT TRUE,        -- FALSE = dado de baja
    PRIMARY KEY (id),
    UNIQUE KEY uk_usuarios_usuario (usuario),
    UNIQUE KEY uk_usuarios_email (email),
    CONSTRAINT chk_usuarios_tipo CHECK (tipo IN ('propietario', 'cliente'))
) ENGINE=InnoDB;

-- ============================================================
--  TABLA pizzas
-- ============================================================
CREATE TABLE pizzas (
    id           INT           NOT NULL AUTO_INCREMENT,
    nombre       VARCHAR(100)  NOT NULL,
    descripcion  VARCHAR(255),
    precio       DECIMAL(8,2)  NOT NULL,
    imagen       VARCHAR(255),                        -- Ruta de la imagen
    activa       BOOLEAN       NOT NULL DEFAULT TRUE, -- FALSE = dada de baja (no sale en la carta)
    PRIMARY KEY (id),
    CONSTRAINT chk_pizzas_precio CHECK (precio >= 0)
) ENGINE=InnoDB;

-- ============================================================
--  TABLA pedidos
-- ============================================================
CREATE TABLE pedidos (
    id          INT           NOT NULL AUTO_INCREMENT,
    id_usuario  INT           NOT NULL,
    id_pizza    INT           NOT NULL,
    fecha       DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    cantidad    INT           NOT NULL DEFAULT 1,
    precio      DECIMAL(8,2)  NOT NULL,   -- Precio de la pizza en el momento de la compra
    importe     DECIMAL(8,2)  NOT NULL,   -- cantidad * precio
    estado      VARCHAR(30)   NOT NULL DEFAULT 'Pendiente',
    PRIMARY KEY (id),
    CONSTRAINT fk_pedidos_usuario FOREIGN KEY (id_usuario) REFERENCES usuarios(id),
    CONSTRAINT fk_pedidos_pizza   FOREIGN KEY (id_pizza)   REFERENCES pizzas(id),
    CONSTRAINT chk_pedidos_cantidad CHECK (cantidad > 0),
    CONSTRAINT chk_pedidos_estado CHECK (estado IN ('Pendiente', 'En proceso', 'A recoger'))
) ENGINE=InnoDB;

-- ============================================================
--  DATOS DE EJEMPLO
-- ============================================================

-- ---------- USUARIOS ----------
-- Contraseñas en texto plano SOLO para facilitar las pruebas de la práctica
-- (ver nota al final del script sobre cómo cifrarlas)
INSERT INTO usuarios (nombre, usuario, email, password, tipo, activo) VALUES
('Marco Rossi',       'admin',  'admin@bellapizza.com', 'admin123', 'propietario', TRUE),   -- id 1
('Laura García',      'laura',  'laura@correo.com',     '1234',     'cliente',     TRUE),   -- id 2
('Carlos Ruiz',       'carlos', 'carlos@correo.com',    '1234',     'cliente',     TRUE),   -- id 3
('Ana Torres',        'ana',    'ana@correo.com',       '1234',     'cliente',     TRUE),   -- id 4
('Pedro Sánchez',     'pedro',  'pedro@correo.com',     '1234',     'cliente',     TRUE),   -- id 5
('Lucía Fernández',   'lucia',  'lucia@correo.com',     '1234',     'cliente',     TRUE),   -- id 6
('Miguel Navarro',    'miguel', 'miguel@correo.com',    '1234',     'cliente',     FALSE);  -- id 7 (dado de baja)

-- ---------- PIZZAS ----------
INSERT INTO pizzas (nombre, descripcion, precio, imagen, activa) VALUES
('Margarita',     'Tomate, mozzarella y albahaca fresca',                       9.00,  'margarita.png',     TRUE),   -- id 1
('Pepperoni',     'Tomate, mozzarella y abundante pepperoni',                  11.00,  'pepperoni.png',     TRUE),   -- id 2
('Cuatro Quesos', 'Mozzarella, gorgonzola, parmesano y queso de cabra',        12.00,  'cuatro_quesos.png', TRUE),   -- id 3
('Campestre',     'Tomate, mozzarella, champiñones, pimiento y cebolla',       12.00,  'campestre.png',     TRUE),   -- id 4
('Barbacoa',      'Salsa barbacoa, mozzarella, pollo, bacon y cebolla',        12.50,  'barbacoa.png',      TRUE),   -- id 5
('Hawaiana',      'Tomate, mozzarella, jamón york y piña',                     10.50,  'hawaiana.png',      TRUE),   -- id 6
('Carbonara',     'Nata, mozzarella, bacon, champiñón y huevo',                11.50,  'carbonara.png',     TRUE),   -- id 7
('Vegetariana',   'Tomate, mozzarella, calabacín, berenjena y pimiento',       11.00,  'vegetariana.png',   FALSE);  -- id 8 (dada de baja)

-- ---------- PEDIDOS ----------
-- (id_usuario, id_pizza, fecha, cantidad, precio, importe, estado)
INSERT INTO pedidos (id_usuario, id_pizza, fecha, cantidad, precio, importe, estado) VALUES
-- Laura García
(2, 1, '2025-04-14 20:15:00', 2,  9.00, 18.00, 'Pendiente'),
(2, 3, '2025-04-10 21:00:00', 1, 12.00, 12.00, 'A recoger'),
(2, 2, '2025-04-02 13:45:00', 1, 11.00, 11.00, 'A recoger'),
(2, 4, '2025-03-28 20:30:00', 1, 12.00, 12.00, 'A recoger'),
-- Carlos Ruiz
(3, 2, '2025-04-14 19:50:00', 1, 11.00, 11.00, 'En proceso'),
(3, 1, '2025-04-05 14:10:00', 1,  9.00,  9.00, 'A recoger'),
(3, 5, '2025-03-30 21:20:00', 2, 12.50, 25.00, 'A recoger'),
-- Ana Torres
(4, 3, '2025-04-13 20:40:00', 1, 12.00, 12.00, 'A recoger'),
(4, 6, '2025-04-08 13:30:00', 1, 10.50, 10.50, 'A recoger'),
-- Pedro Sánchez
(5, 7, '2025-04-12 21:05:00', 1, 11.50, 11.50, 'En proceso'),
(5, 1, '2025-04-01 20:00:00', 3,  9.00, 27.00, 'A recoger'),
-- Lucía Fernández
(6, 4, '2025-04-11 14:00:00', 1, 12.00, 12.00, 'A recoger'),
-- Miguel Navarro (cliente dado de baja, pizza dada de baja)
(7, 8, '2025-03-20 20:00:00', 1, 11.00, 11.00, 'A recoger');


-- ============================================================
--  CONSULTAS ÚTILES PARA LA APLICACIÓN (JDBC)
-- ============================================================

-- Login (solo usuarios activos):
--   SELECT * FROM usuarios WHERE usuario = ? AND password = ? AND activo = TRUE;

-- Carta de pizzas del cliente (solo activas):
--   SELECT * FROM pizzas WHERE activa = TRUE;

-- Inicio del propietario:
--   SELECT COUNT(*) FROM pizzas   WHERE activa = TRUE;
--   SELECT COUNT(*) FROM usuarios WHERE tipo = 'cliente' AND activo = TRUE;
--   SELECT COUNT(*) FROM pedidos;
--   SELECT IFNULL(SUM(importe), 0) FROM pedidos;

-- Top 5 clientes que más pizzas han comprado:
--   SELECT u.nombre, SUM(p.cantidad) AS total_pizzas
--   FROM pedidos p
--   JOIN usuarios u ON u.id = p.id_usuario
--   GROUP BY u.id, u.nombre
--   ORDER BY total_pizzas DESC
--   LIMIT 5;

-- Pedidos del propietario (con nombre de cliente y pizza):
--   SELECT p.id, u.nombre AS cliente, pz.nombre AS pizza, p.fecha, p.cantidad, p.importe, p.estado
--   FROM pedidos p
--   JOIN usuarios u ON u.id = p.id_usuario
--   JOIN pizzas pz  ON pz.id = p.id_pizza
--   ORDER BY p.fecha DESC;

-- Mis pedidos (cliente):
--   SELECT p.fecha, pz.nombre AS pizza, p.precio, p.estado
--   FROM pedidos p
--   JOIN pizzas pz ON pz.id = p.id_pizza
--   WHERE p.id_usuario = ?
--   ORDER BY p.fecha DESC;

-- Cambiar estado de un pedido:
--   UPDATE pedidos SET estado = ? WHERE id = ?;

-- Dar de baja pizza / cliente (baja lógica, NO se borra):
--   UPDATE pizzas   SET activa = FALSE WHERE id = ?;
--   UPDATE usuarios SET activo = FALSE WHERE id = ?;

-- ============================================================
--  NOTA SOBRE LAS CONTRASEÑAS
--  Para guardarlas cifradas (recomendado), puedes usar SHA-256:
--    INSERT INTO usuarios (...) VALUES (..., SHA2('1234', 256), ...);
--  y en el login comparar con:  password = SHA2(?, 256)
--  (o bien cifrar desde Java con MessageDigest / BCrypt).
-- ============================================================
