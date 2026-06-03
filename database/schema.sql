CREATE DATABASE manolo_db;

-- Ejecutar lo siguiente dentro de la base de datos manolo_db

CREATE TABLE usuarios (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100),
    email VARCHAR(150) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    rol VARCHAR(20),
    telefono VARCHAR(30),
    direccion VARCHAR(255),
    fecha_registro DATE,
    activo BOOLEAN
);

CREATE TABLE productos (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100),
    descripcion VARCHAR(1000),
    precio DOUBLE PRECISION,
    stock INTEGER,
    categoria VARCHAR(100)
);

-- Usuarios de ejemplo.
-- Las contraseñas reales se deben crear desde /api/auth/register para que queden cifradas.

INSERT INTO productos (nombre, descripcion, precio, stock, categoria)
VALUES
('Teclado gaming', 'Teclado mecanico con luces', 49.99, 10, 'gaming'),
('Raton inalambrico', 'Raton para ordenador', 19.99, 25, 'informatica'),
('Monitor 24 pulgadas', 'Monitor Full HD', 129.99, 5, 'pantallas');
