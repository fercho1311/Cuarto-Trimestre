USE personal;
SELECT * FROM nacionalidad;

SET AUTOCOMMIT=0;

-- Crea un procedimiento que permita realizar un INSERT en la tabla nacionalidad, antes del insert inicie transac.
-- Después de llamar al procedimiento debe permitir registrar a disco los datos o bien hacer una reversión (commit o rollback). 

DROP PROCEDURE IF EXISTS insertar_nacionalidad;
DELIMITER $$
CREATE PROCEDURE insertar_nacionalidad(
    IN _idnacionalidad INT,
    IN _pais VARCHAR(45)
)
BEGIN
    START TRANSACTION;

    INSERT INTO nacionalidad
    VALUES (_idnacionalidad, _pais);
END;
$$

CALL insertar_nacionalidad(9, 'Argentina');
COMMIT;
ROLLBACK;

-- Crea un procedimiento que permita realizar un INSERT en la tabla persona, antes del insert inicie transac.
-- Después de llamar al procedimiento debe permitir registrar a disco los datos o bien hacer una reversión (commit o rollback).

DROP PROCEDURE IF EXISTS insertar_persona;
DELIMITER $$
CREATE PROCEDURE insertar_persona(
    IN _idpersona INT,
    IN _nombre VARCHAR(45),
    IN _apellido VARCHAR(45),
    IN _correo VARCHAR(45),
    IN _fechanac DATE,
    IN _estatus VARCHAR(8)
)
BEGIN
    START TRANSACTION;

    INSERT INTO persona
    VALUES (
        _idpersona,
        _nombre,
        _apellido,
        _correo,
        _fechanac,
        _estatus
    );
END;
$$

CALL insertar_persona(
    13,
    'Fernando',
    'Castellanos',
    'fernando@gmail.com',
    '2000-06-15',
    'Mayor'
);

SELECT * FROM persona;
COMMIT;
ROLLBACK;