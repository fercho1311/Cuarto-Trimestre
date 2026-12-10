use personal;

create unique index idpersona_indice on persona(idpersona);
create unique index correo_indice on persona(correo);
create index apellido_indice on persona(apellido);
create unique index idnacionalidad_indice on nacionalidad(idnacionalidad);

show index from persona;
show index from nacionalidad;


-- Crea las siguientes funciones:

-- Una función que calcule un descuento del 10% sobre el salario de un empleado.

DROP FUNCTION IF EXISTS descuento_salario;
DELIMITER $$
create function descuento_salario(dato decimal(10,2)) returns decimal (10,2) DETERMINISTIC
begin
	declare descuento_salario decimal (10,2);
    set descuento_salario=dato*0.1;
return descuento_salario;
end;
$$

SELECT descuento_salario(5000);

-- Una función que calcule el IGSS (4.83%) sobre el salario de un empleado.

DROP FUNCTION IF EXISTS calculo_igss;
DELIMITER $$
create function calculo_igss(dato decimal(10,2)) returns decimal (10,2) DETERMINISTIC
begin
	declare calculo_igss decimal (10,2);
    set calculo_igss=dato*0.0483;
return calculo_igss;
end;
$$

SELECT calculo_igss(5000);

-- Una función que calcule el seguro del empleado del 15% sobre el salario.

DROP FUNCTION IF EXISTS calculo_seguro;
DELIMITER $$
create function calculo_seguro(dato decimal(10,2)) returns decimal (10,2) DETERMINISTIC
begin
	declare calculo_seguro decimal (10,2);
    set calculo_seguro=dato*0.15;
return calculo_seguro;
end;
$$

SELECT calculo_seguro(5000);

