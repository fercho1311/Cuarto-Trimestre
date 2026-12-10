use personal;
select * from persona;

alter table persona add fechanac date;
alter table persona add estatus varchar(8);

select * from nacionalidad;

-- call procedimiento1(idnacionalidad,pais);

Drop procedure if exists procedimiento1;
DELIMITER $$
create procedure procedimiento1(
in _idnacionalidad int,
in _pais varchar(45)
)
begin
	insert into nacionalidad (idnacionalidad, pais)values(_idnacionalidad, _pais);
end
$$

call procedimiento1("6","Nicaragua");
call procedimiento1(7, 'Panamá');

-- Haga un procedimiento que al llamarlo se le puedan enviar parámetros y haga un insert en la tabla persona, 
-- al mismo tiempo por medio de un IF que evalúe fechanac, si es mayor de edad que guarde en el campo estatus ‘Mayor’ de lo contrario ‘Menor’.

Drop procedure if exists procedimiento2;
DELIMITER $$
create procedure procedimiento2(
in _idpersona int,
in _nombre varchar(45),
in _apellido varchar(45),
in _correo varchar(45),
in _fechanac date
)
begin
	declare _estatus varchar(8);
if timestampdiff(year, _fechanac, curdate()) >=18 then
	set _estatus="Mayor";
else
	set _estatus="Menor";
end if;
	insert into persona values(_idpersona, _nombre, _apellido, _correo, _fechanac, _estatus);
end;
$$

UPDATE persona SET fechanac = '2000-05-15' WHERE idpersona = 1;
UPDATE persona SET fechanac = '1995-08-20' WHERE idpersona = 2;
UPDATE persona SET fechanac = '2010-03-10' WHERE idpersona = 3;
UPDATE persona SET fechanac = '2002-11-25' WHERE idpersona = 4;
UPDATE persona SET fechanac = '2008-06-12' WHERE idpersona = 5;
UPDATE persona SET fechanac = '1998-09-18' WHERE idpersona = 6;
UPDATE persona SET fechanac = '2012-01-30' WHERE idpersona = 7;
UPDATE persona SET fechanac = '2001-04-22' WHERE idpersona = 8;
UPDATE persona SET fechanac = '2005-12-05' WHERE idpersona = 9;
UPDATE persona SET fechanac = '1990-07-14' WHERE idpersona = 10;

call procedimiento2(11, "Andrea", "Lopez", "andrea@gmail.com", "2000-05-15");
call procedimiento2(12, "Diego", "Perez", "diego@gmail.com", "2012-08-20");

select * from persona;