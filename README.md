# CineTicket
Sistema de gestión de entradas de cine

En el xampp; Crear CineTicket y después crear dos bases de datos distintas---------->

CREATE TABLE clientes (
    rut VARCHAR(15) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(100) NOT NULL
);

-------Distintas tablas------------

CREATE TABLE entradas (
    codigo VARCHAR(10) PRIMARY KEY,
    tipo VARCHAR(20) NOT NULL,
    pelicula VARCHAR(100) NOT NULL,
    fecha DATE NOT NULL,
    horario VARCHAR(20) NOT NULL,
    numero_asiento VARCHAR(10) NOT NULL,
    estado VARCHAR(20) NOT NULL,
    precio DOUBLE NOT NULL,
    cliente_rut VARCHAR(15) NOT NULL,
    sector VARCHAR(50),
    fila VARCHAR(10),
    tipo_proyeccion VARCHAR(50),
    lentes_incluidos BOOLEAN,
    categoria_asiento VARCHAR(50),
    beneficio_incluido VARCHAR(100),
    FOREIGN KEY (cliente_rut) REFERENCES clientes(rut)
);
