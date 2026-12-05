drop database cvi;

create database cvi character set utf8mb4 collate utf8mb4_unicode_ci;

use cvi;

CREATE USER 'cvi_app'@'localhost'
IDENTIFIED BY 'contrasena';

GRANT ALL
ON cvi.*
TO 'cvi_app'@'localhost';


create table establecimiento(
                                id_establecimiento int auto_increment,
                                nombre varchar(100) not null,
                                telefono_de_contacto varchar(14) not null,
                                correo varchar(100) not null,

                                primary key (id_establecimiento),

                                constraint uq_establecimiento_telefono unique(telefono_de_contacto)
);

create table cliente(
                        id_cliente int auto_increment,
                        nombre varchar(100) not null,
                        apellidos varchar(100) not null,
                        correo varchar(100) not null,
                        telefono_de_contacto varchar(14) default "",
                        primary key(id_cliente),

                        constraint uq_cliente_correo unique(correo)

);

create table trabajador(
                           id_trabajador int auto_increment,
                           nombre varchar(100) not null,
                           apellidos varchar(100) not null,
                           correo varchar(100) not null,
                           telefono_de_contacto varchar(14) default "",
                           id_establecimiento int not null,

                           primary key(id_trabajador),
                           constraint fk_trabajador_establecimiento foreign key (id_establecimiento)
                               references establecimiento(id_establecimiento),

                           constraint uq_trabajador_correo unique(correo)

);

create table producto(
                         id_producto int auto_increment,
                         nombre varchar(100) not null,
                         descripcion varchar(300) default "",
                         precio decimal(10,2) default 0,
                         disponibilidad boolean default true,
                         id_establecimiento int not null,
                         primary key(id_producto),
                         constraint fk_producto_establecimiento foreign key (id_establecimiento)
                             references establecimiento(id_establecimiento),

                         constraint producto_precio
                             check (precio >=0 ) #precios no negativos
);

create table pedido(
                       id_pedido int auto_increment,
                       fecha datetime(6) not null,
                       estado varchar(30) not null default 'en proceso',
                       id_cliente int not null,
                       id_trabajador int not null,

                       primary key(id_pedido),

                       constraint fk_pedido_cliente foreign key (id_cliente) references cliente(id_cliente),
                       constraint fk_pedido_trabajador foreign key (id_trabajador) references trabajador(id_trabajador)
);


CREATE TABLE pago (
                      id_pago int auto_increment,
                      fecha_pago datetime(6) not null,
                      monto decimal(10,2) not null,
                      metodo_pago varchar(30) not null,
                      estado_pago VARCHAR(30) not null default'pendiente',
                      id_pedido int not null,

                      primary key (id_pago),

                      constraint fk_pago_cliente foreign key (id_pedido) references pedido(id_pedido),
                      constraint chk_pago_monto check (monto >= 0) #el monto no debe ser 0 o negativo
);


create table detalle_pedido(
                               id_detalle int auto_increment,
                               id_pedido int not null,
                               id_producto int not null,
                               cantidad int not null,
                               precio_unitario decimal(10,2) not null,

                               primary key(id_detalle),

                               constraint fk_detalle_pedido foreign key (id_pedido) references pedido(id_pedido),
                               constraint fk_detalle_producto foreign key (id_producto) references producto(id_producto),

                               constraint chk_detalle_cantidad
                                   check (cantidad >= 0), #cantidad no negativas

	constraint chk_detalle_pedido_precio
		check (precio_unitario >= 0) #precios no negativos
);


ALTER TABLE detalle_pedido
    ADD CONSTRAINT uq_detalle_pedido_producto
        UNIQUE (id_pedido, id_producto);

ALTER TABLE producto
    MODIFY COLUMN precio DECIMAL(10,2) DEFAULT 0;



#datos de ejemplo generados con ia

-- ==========================================
-- ESTABLECIMIENTO
-- ==========================================

INSERT INTO establecimiento
(id_establecimiento, nombre, telefono_de_contacto, correo)
VALUES
(1, 'base', '0000000000', 'base'),
(2, 'Frijolitos magicos', '5555114499', 'frijolitos@magicos.com');



-- ==========================================
-- TRABAJADORES
-- ==========================================

INSERT INTO trabajador
(id_trabajador, nombre, apellidos, correo, telefono_de_contacto, id_establecimiento)
VALUES
    (1, 'Venta', 'En Linea', 'ventaenlinea', '', 1),
    (2, 'Carlos', 'Ramírez López', 'carlos.ramirez@magicos.com', '5551000001', 2),
    (3, 'María', 'González Pérez', 'maria.gonzalez@magicos.com', '5551000002', 2),
    (4, 'José', 'Martínez Torres', 'jose.martinez@magicos.com', '5551000003', 2),
    (5, 'Ana', 'Hernández Ruiz', 'ana.hernandez@magicos.com', '5551000004', 2),
    (6, 'Luis', 'Morales Sánchez', 'luis.morales@magicos.com', '5551000005', 2);


-- ==========================================
-- CLIENTES
-- ==========================================

INSERT INTO cliente
(id_cliente, nombre, apellidos, correo, telefono_de_contacto)
VALUES
    (1, 'Juan', 'Pérez García', 'juan.perez@cvi.com', '5552000001'),
    (2, 'Laura', 'López Hernández', 'laura.lopez@cvi.com', '5552000002'),
    (3, 'Miguel', 'Sánchez Ramírez', 'miguel.sanchez@cvi.com', '5552000003'),
    (4, 'Carlos', 'Ramírez Torres', 'carlos.ramirez@cvi.com', '5552000004'),
    (5, 'María', 'González Flores', 'maria.gonzalez@cvi.com', '5552000005'),
    (6, 'José', 'Martínez Castillo', 'jose.martinez@cvi.com', '5552000006'),
    (7, 'Ana', 'Rodríguez Morales', 'ana.rodriguez@cvi.com', '5552000007'),
    (8, 'Pedro', 'Fernández Cruz', 'pedro.fernandez@cvi.com', '5552000008'),
    (9, 'Sofía', 'Díaz Mendoza', 'sofia.diaz@cvi.com', '5552000009'),
    (10, 'Daniel', 'Hernández Vargas', 'daniel.hernandez@cvi.com', '5552000010'),
    (11, 'Valeria', 'Torres Jiménez', 'valeria.torres@cvi.com', '5552000011'),
    (12, 'Alejandro', 'Ruiz Sánchez', 'alejandro.ruiz@cvi.com', '5552000012'),
    (13, 'Gabriela', 'Moreno Ortiz', 'gabriela.moreno@cvi.com', '5552000013'),
    (14, 'Fernando', 'Álvarez Romero', 'fernando.alvarez@cvi.com', '5552000014'),
    (15, 'Camila', 'Navarro Reyes', 'camila.navarro@cvi.com', '5552000015'),
    (16, 'Ricardo', 'Mendoza Silva', 'ricardo.mendoza@cvi.com', '5552000016'),
    (17, 'Isabella', 'Castro Vega', 'isabella.castro@cvi.com', '5552000017'),
    (18, 'Andrés', 'Ortega Ríos', 'andres.ortega@cvi.com', '5552000018'),
    (19, 'Daniela', 'Medina Campos', 'daniela.medina@cvi.com', '5552000019'),
    (20, 'Roberto', 'Flores Aguilar', 'roberto.flores@cvi.com', '5552000020'),
    (21, 'Lucía', 'Vargas Delgado', 'lucia.vargas@cvi.com', '5552000021'),
    (22, 'Emilio', 'Rojas Cabrera', 'emilio.rojas@cvi.com', '5552000022'),
    (23, 'Natalia', 'Guerrero Ponce', 'natalia.guerrero@cvi.com', '5552000023');

-- ==========================================
-- PRODUCTOS / MENÚ
-- ==========================================

INSERT INTO producto
(id_producto, nombre, descripcion, precio, id_establecimiento)
VALUES
    (1, 'Hamburguesa Clásica',
     'Hamburguesa con carne, queso, lechuga, tomate y aderezo de la casa',
     145.00, 2),

    (2, 'Hamburguesa BBQ',
     'Hamburguesa con carne, queso, tocino y salsa BBQ',
     175.00, 2),

    (3, 'Hamburguesa Especial',
     'Hamburguesa doble con queso, tocino, cebolla caramelizada y salsa especial',
     210.00, 2),

    (4, 'Pizza Pepperoni',
     'Pizza mediana con queso mozzarella y pepperoni',
     220.00, 2),

    (5, 'Pizza Hawaiana',
     'Pizza mediana con jamón, piña y queso mozzarella',
     215.00, 2);


-- ==========================================
-- PEDIDO
-- ==========================================

INSERT INTO pedido
(id_pedido, fecha, estado, id_cliente, id_trabajador)
VALUES
    (1, '2024-01-05', 'entregado', 1, 2), -- Juan, pedido 1
    (2, '2024-01-07', 'entregado', 2, 3), -- Laura, pedido 1
    (3, '2024-01-10', 'entregado', 3, 4), -- Miguel, pedido 1
    (4, '2024-01-12', 'listo',    1, 5), -- Juan, pedido 2 (mismo cliente, otro día)
    (5, '2024-01-15', 'en proceso', 2, 6), -- Laura, pedido 2
    (6, '2024-01-15', 'cancelado', 3, 2); -- Miguel, pedido 2 (mismo día que otro pedido de Miguel no aplica, pero distinto folio)



INSERT INTO pago
(id_pedido, fecha_pago, monto, metodo_pago, estado_pago)
VALUES
    (1, '2024-01-05 12:00:00', 1070.00, 'tarjeta', 'pendiente'),
    (2, '2024-02-07 13:00:00', 595.00, 'efectivo', 'pendiente'),
    (3, '2024-03-10 14:00:00', 755.00, 'transferencia', 'aprobado'),
    (4, '2024-04-12 15:00:00', 580.00, 'tarjeta', 'rechazado');


-- ==========================================
-- DETALLE DE PEDIDOS (líneas por producto)
-- ==========================================

INSERT INTO detalle_pedido
(id_detalle, id_pedido, id_producto, cantidad, precio_unitario)
VALUES
-- Pedido 1: Juan pide 3 productos distintos
(1, 1, 1, 2, 145.00),
(2, 1, 4, 1, 220.00),
(3, 1, 5, 3, 215.00),

-- Pedido 2: Laura pide 2 productos
(4, 2, 2, 1, 175.00),
(5, 2, 3, 2, 210.00),

-- Pedido 3: Miguel pide 4 productos (todo el menú menos uno)
(6, 3, 1, 1, 145.00),
(7, 3, 2, 1, 175.00),
(8, 3, 4, 1, 220.00),
(9, 3, 5, 1, 215.00),

-- Pedido 4: Juan vuelve a pedir, un solo producto pero varias piezas
(10, 4, 1, 4, 145.00),

-- Pedido 5: Laura pide de nuevo
(11, 5, 3, 2, 210.00),
(12, 5, 4, 1, 220.00),

-- Pedido 6: Miguel, pedido cancelado (aun así queda registrado el detalle)
(13, 6, 2, 1, 175.00);




