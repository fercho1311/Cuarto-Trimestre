use personal;

select * from persona;
select * from control;

INSERT INTO persona (idpersona, nombre, apellido, correo) VALUES
(6, 'Luis', 'Perez', 'luis@gmail.com'),
(7, 'Sofia', 'Castillo', 'sofia@gmail.com'),
(8, 'Miguel', 'Torres', 'miguel@gmail.com'),
(9, 'Laura', 'Mendez', 'laura@gmail.com'),
(10, 'Daniel', 'Morales', 'daniel@gmail.com');

-- 1. Realice las siguientes subconsultas:

	-- Muestre el nombre de las personas que _no_ tienen asignada una nacionalidad.

select nombre from persona where idpersona 
NOT IN
(select idpersona from control);

	-- Muestre el nombre de las personas que _tienen_ asignada una nacionalidad.

select nombre from persona where idpersona 
IN
(select idpersona from control);

	-- Muestre el apellido de las personas que _no_ tienen asignada una nacionalidad.
    
select apellido from persona where idpersona 
NOT IN
(select idpersona from control);
    
 -- 2. Crear las siguientes vistas:
 
	-- Mostrar nombre, apellido, correo de la tabla persona y país de nacionalidad (INNER JOIN).

CREATE VIEW vista_personas_nacionalidad AS

SELECT p.nombre, p.apellido, p.correo, n.pais FROM persona p
INNER JOIN control c
    ON p.idpersona = c.idpersona
INNER JOIN nacionalidad n
    ON c.idnacionalidad = n.idnacionalidad;
 
 SELECT * FROM vista_personas_nacionalidad;
 
	-- Mostrar apellido de la tabla persona y el id de nacionalidad (INNER JOIN).

CREATE VIEW vista_apellido_nacionalidad AS

SELECT p.apellido, c.idnacionalidad FROM persona p
INNER JOIN control c
    ON p.idpersona = c.idpersona;
    
SELECT * FROM vista_apellido_nacionalidad;

	-- Mostrar nombre, apellido y correo.

CREATE VIEW vista_datos_personales AS
SELECT nombre, apellido, correo FROM persona;

SELECT * FROM vista_datos_personales;