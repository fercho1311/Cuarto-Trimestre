use personal;

select * from nacionalidad;
Describe nacionalidad;

create table bitacoraElimina
(idReg int primary key not null auto_increment,
idnacionalidadold int,
fechareg datetime,
usuario varchar(25));

select * from bitacoraElimina;

-- Crear un trigger que permita llevar una bitácora de quien elimina registros de la tabla "nacionalidad".
-- Datos a registrar en la tabla bitacoraelimina: idnacionalidad, fecha/hora de eliminación, usuario que lo eliminó.

create trigger bitacoraElimina before delete on nacionalidad for each row
insert into bitacoraElimina values(null, old.idnacionalidad, now(), current_user());

-- 2 Mexico
-- 7 Panamá

select * from nacionalidad where idnacionalidad = 7;
delete from nacionalidad where idnacionalidad = 7;


-- Crear un trigger que permita llevar una bitácora de quien actualiza registros de la tabla "nacionalidad".
-- Datos a registrar en la tabla bitacoraactualiza: idnacionalidad, fecha/hora de actualización, usuario que lo actualizó.

create table bitacoraActualiza
(idReg int primary key not null auto_increment,
idnacionalidadnew int,
fechareg datetime,
usuario varchar(25));

select * from bitacoraActualiza;

drop trigger if exists bitacoraActualiza;
create trigger bitacoraActualiza after insert on nacionalidad for each row
insert into bitacoraActualiza values(null, new.idnacionalidad, now(), current_user());

insert nacionalidad set idnacionalidad = 7, pais = "Panamá";
insert nacionalidad set idnacionalidad = 8, pais = "Colombia";