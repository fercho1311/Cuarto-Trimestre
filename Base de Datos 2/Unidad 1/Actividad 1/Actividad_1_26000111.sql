Create database Personal;
Use Personal;

Create table persona(
	idpersona int primary key,
    nombre varchar(45) not null,
    apellido varchar(45) not null,
    correo varchar(45) not null
);

Create table nacionalidad(
	idnacionalidad int primary key,
    pais varchar(45) not null
);

Create table control(
	idcontrol int primary key,
    idpersona int not null,
    idnacionalidad int not null,
    fecha date,
    index(idpersona),
    foreign key(idpersona) references persona(idpersona),
    index(idnacionalidad),
    foreign key(idnacionalidad) references nacionalidad(idnacionalidad)
);

Insert into persona (idpersona, nombre, apellido, correo) values
(1, 'Carlos', 'Lopez', 'carlos@gmail.com'),
(2, 'Maria', 'Garcia', 'maria@gmail.com'),
(3, 'Jose', 'Hernandez', 'jose@gmail.com'),
(4, 'Ana', 'Martinez', 'ana@gmail.com'),
(5, 'Pedro', 'Ramirez', 'pedro@gmail.com');

Insert into nacionalidad (idnacionalidad, pais) values
(1, 'Guatemala'),
(2, 'Mexico'),
(3, 'El Salvador'),
(4, 'Honduras'),
(5, 'Costa Rica');

Insert into control (idcontrol, idpersona, idnacionalidad, fecha) values
(1, 1, 1, '2026-01-15'),
(2, 2, 2, '2026-02-20'),
(3, 3, 3, '2026-03-10'),
(4, 4, 4, '2026-04-05'),
(5, 5, 5, '2026-05-25');

select * from persona;
select * from nacionalidad;
select * from control;

use mysql;
select * from user;
create user 'sam'@'localhost' identified by 'galileo';
show grants for 'sam'@'localhost';
grant select on personal.* to 'sam'@'localhost';

create user 'Andy'@'%' identified by 'actividad1';
show grants for 'Andy'@'%';
grant select, insert, update, delete, create, alter on personal.* to 'Andy'@'%';

create user 'backup'@'localhost' identified by 'galileo';
grant create, insert, alter, references, drop, process, event, lock tables, select, show databases on *.* to 'backup'@'localhost';