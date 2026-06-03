# Manolo Project DAM1

Proyecto sencillo para 1º DAM con Spring Boot, Java 17, PostgreSQL, HTML, CSS y JavaScript.

## Como ejecutar

1. Crear una base de datos en PostgreSQL llamada `manolo_db`.
2. Revisar usuario y contraseña en `src/main/resources/application.properties`.
3. Ejecutar el proyecto desde Eclipse:
   - Click derecho sobre `ManoloProyectApplication.java`
   - Run As > Java Application
4. Abrir:

http://localhost:8080/index.html

## Endpoints principales

### Auth

- POST `/api/auth/register`
- POST `/api/auth/login`
- POST `/api/auth/logout`

### Productos

- GET `/api/products`
- GET `/api/products/{id}`
- POST `/api/products`
- PUT `/api/products/{id}`
- DELETE `/api/products/{id}`

Filtros:

`/api/products?categoria=gaming&minPrecio=10&maxPrecio=100&enStock=true&search=teclado&ordenarPor=precio&direccion=asc`

### Usuarios

- GET `/api/users`
- POST `/api/users`
- PUT `/api/users/{id}`
- DELETE `/api/users/{id}`

## Nota

La seguridad es sencilla para poder explicarla en clase. El login devuelve un token simple como `1-ADMIN` o `2-USER`.
No es JWT real, pero permite demostrar login, roles y restriccion basica de funcionalidades.
