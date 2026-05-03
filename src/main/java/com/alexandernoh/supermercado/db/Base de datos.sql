drop database if exists tiendadb_in5bm;
create database tiendadb_in5bm;
use tiendadb_in5bm;


create table usuarios (
 codigo_usuario int primary key auto_increment,
 username varchar(45) not null,
 password varchar(255) not null,
 email varchar(60) not null unique,
 rol varchar(45) not null,
 estado boolean default true
);

create table clientes (
 dpi_cliente bigint primary key,
 nombre_cliente varchar(50) not null,
 apellido_cliente varchar(50) not null,
 direccion varchar(100) not null,
 estado boolean default true
);


create table productos (
 codigo_producto int primary key auto_increment,
 nombre_producto varchar(60) not null,
 precio decimal(10,2) not null,
 stock int not null,
 estado boolean default true
);


create table ventas (
 codigo_venta int primary key auto_increment,
 fecha_venta date not null,
 total decimal(10,2) not null,
 estado varchar(20) not null default 'CARRITO',
  clientes_dpi_cliente bigint null,
 usuarios_codigo_usuario int not null,
 constraint fk_ventas_clientes
 foreign key (clientes_dpi_cliente)
 references clientes(dpi_cliente)
 on delete cascade,
 constraint fk_ventas_usuarios
 foreign key (usuarios_codigo_usuario)
 references usuarios(codigo_usuario)
 on delete cascade
);


create table detalleventa (
 codigo_detalle_venta int primary key auto_increment,
 cantidad int not null,
 precio_unitario decimal(10,2) not null,
 subtotal decimal(10,2) not null,
 productos_codigo_producto int not null,
 ventas_codigo_venta int not null,
 constraint fk_codigo_producto
 foreign key (productos_codigo_producto)
 references productos(codigo_producto)
 on delete cascade,
 constraint fk_codigo_venta
 foreign key (ventas_codigo_venta)
 references ventas(codigo_venta)
 on delete cascade
);


insert into usuarios (username, password, email, rol, estado) values
 ('admin', '$2a$10$7QJ9v1X5zXQWl5Q9Wz0l3e7Z8lQ9Qz0zQz0zQz0zQz0zQz0zQz0zQ', 'admin@gmail.com', 'ADMIN', true),
 ('juan',  '$2a$10$7QJ9v1X5zXQWl5Q9Wz0l3e7Z8lQ9Qz0zQz0zQz0zQz0zQz0zQz0zQ', 'juan@gmail.com',  'USER', true),
 ('maria', '$2a$10$7QJ9v1X5zXQWl5Q9Wz0l3e7Z8lQ9Qz0zQz0zQz0zQz0zQz0zQz0zQ', 'maria@gmail.com', 'USER', true);

insert into clientes (dpi_cliente, nombre_cliente, apellido_cliente, direccion, estado) values
 (1234567890101, 'Carlos', 'Lopez', 'Zona 1, Guatemala', true),
 (1234567890102, 'Ana', 'Perez', 'Zona 5, Guatemala', true),
 (1234567890103, 'Luis', 'Ramirez', 'Zona 10, Guatemala', true);

insert into productos (nombre_producto, precio, stock, estado) values
 ('Arroz 1kg', 8.50, 100, true),
 ('Azucar 1kg', 7.25, 80, true),
 ('Leche 1L', 6.75, 60, true),
 ('Pan', 1.50, 200, true),
 ('Huevos docena', 18.00, 50, true);


insert into ventas (fecha_venta, total, estado, clientes_dpi_cliente, usuarios_codigo_usuario) values
 ('2026-05-01', 25.00, 'FINALIZADA', 1234567890101, 1),
 ('2026-05-02', 40.50, 'FINALIZADA', 1234567890102, 1);

insert into detalleventa (cantidad, precio_unitario, subtotal, productos_codigo_producto, ventas_codigo_venta) values
 (2, 8.50, 17.00, 1, 1),
 (1, 7.25, 7.25, 2, 1),
 3, 6.75, 20.25, 3, 2),