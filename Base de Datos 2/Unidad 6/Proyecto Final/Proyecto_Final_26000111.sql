CREATE DATABASE ControlPersonal;

USE ControlPersonal;

DROP TABLE IF EXISTS Personal;
CREATE TABLE Personal(
	CodPersona INT PRIMARY KEY NOT NULL,
    DPI VARCHAR(15),
    Nombres VARCHAR(45),
    Apellidos VARCHAR(45),
    FechaNacimiento DATE,
    Direccion VARCHAR(45),
    CorreoE VARCHAR(45)
);

DROP TABLE IF EXISTS Puesto;
CREATE TABLE Puesto(
	CodPuesto INT PRIMARY KEY NOT NULL,
    NombrePuesto VARCHAR(45),
    Descrip VARCHAR(45),
    SueldoBase DEC(6,2),
    Bono DEC(6,2),
    Bonificacion DEC(6,2)
);

DROP TABLE IF EXISTS Departamento;
CREATE TABLE Departamento(
	CodDepto INT PRIMARY KEY NOT NULL,
    NombreDepto VARCHAR(45),
    Descripcion VARCHAR(45),
    CanEmpleados INT
);

DROP TABLE IF EXISTS Asigna;
CREATE TABLE Asigna(
    CodigoAsigna INT NOT NULL PRIMARY KEY,
    CodPersona INT NOT NULL,
    CodDepto INT NOT NULL,
    CodPuesto INT NOT NULL,
    FechaAsigna DATE,
    FechainicioLab DATE,
    FechfinLab DATE,

    FOREIGN KEY (CodPersona) REFERENCES Personal(CodPersona),
    FOREIGN KEY (CodDepto) REFERENCES Departamento(CodDepto),
    FOREIGN KEY (CodPuesto) REFERENCES Puesto(CodPuesto)
);

-- REGISTROS

INSERT INTO Personal(CodPersona, DPI, Nombres, Apellidos, FechaNacimiento, Direccion, Correoe)
VALUES
(1, '1234567890101', 'Carlos', 'Pineda', '1990-05-15', 'Zona 1', 'carlos@gmail.com'),
(2, '2345678901202', 'Maria', 'Torres', '1988-08-20', 'Zona 2', 'maria@gmail.com'),
(3, '3456789012303', 'Jose', 'Madero', '1995-03-10', 'Zona 3', 'jose@gmail.com'),
(4, '4567890123404', 'Ana', 'Dardon', '1992-11-25', 'Zona 4', 'ana@gmail.com'),
(5, '5678901234505', 'Pedro', 'Lopez', '1985-07-30', 'Zona 5', 'pedro@gmail.com');

SELECT * FROM Personal;

INSERT INTO Puesto(CodPuesto, NombrePuesto, Descrip, SueldoBase, Bono, Bonificacion)
VALUES
(1, 'Supervisor', 'Supervisa al personal', 5000.00, 250.00, 500.00),
(2, 'Administrador de redes', 'Administra redes', 6000.00, 300.00, 600.00),
(3, 'Adm-proyectos', 'Administra proyectos', 7000.00, 350.00, 700.00),
(4, 'Gerente', 'Dirige la empresa', 9000.00, 500.00, 1000.00),
(5, 'Cajero', 'Gestiona los cobros', 3500.00, 150.00, 300.00);

SELECT * FROM Puesto;

INSERT INTO Departamento(CodDepto, NombreDepto, Descripcion, CanEmpleados)
VALUES
(1, 'Recursos Humanos', 'Gestion del personal', 1),
(2, 'Informatica', 'Area de tecnologia', 1),
(3, 'Proyectos', 'Gestion de proyectos', 1),
(4, 'Administracion', 'Gestion administrativa', 1),
(5, 'Contabilidad', 'Control financiero', 1);

SELECT * FROM Departamento;

INSERT INTO Asigna(CodigoAsigna, CodPersona, CodDepto, CodPuesto, FechaAsigna, FechainicioLab, FechfinLab)
VALUES
(1, 1, 1, 1, '2025-01-10', '2025-01-15', NULL),
(2, 2, 2, 2, '2025-02-05', '2025-02-10', NULL),
(3, 3, 3, 3, '2025-03-01', '2025-03-05', NULL),
(4, 4, 4, 4, '2025-04-12', '2025-04-15', NULL),
(5, 5, 5, 5, '2025-05-20', '2025-05-25', NULL);

SELECT * FROM Asigna;

-- INDICES

CREATE UNIQUE INDEX indice_unique_personal ON Personal(CodPersona);

CREATE UNIQUE INDEX indice_unique_puesto ON Puesto(CodPuesto);

CREATE UNIQUE INDEX indice_unique_departamento ON Departamento(CodDepto);

CREATE UNIQUE INDEX indice_unique_asigna ON Asigna(CodigoAsigna);

CREATE INDEX nombres_indice ON Personal(Nombres);

CREATE INDEX apellidos_indice ON Personal(Apellidos);

CREATE INDEX nombrepuesto_indice ON Puesto(NombrePuesto);

CREATE INDEX nombredepto_indice ON Departamento(NombreDepto);

SHOW INDEX FROM Personal;
SHOW INDEX FROM Asigna;
SHOW INDEX FROM Puesto;
SHOW INDEX FROM Departamento;

-- USUARIOS

USE mysql;
SELECT * FROM USER;

/*       USUARIO personal        */

CREATE USER IF NOT EXISTS 'personal'@'localhost' IDENTIFIED BY 'Personal123';

GRANT SELECT, DELETE, UPDATE, INSERT ON ControlPersonal.* TO 'personal'@'localhost';


CREATE USER IF NOT EXISTS 'personal'@'%' IDENTIFIED BY 'Personal123';

GRANT SELECT, DELETE, UPDATE, INSERT ON ControlPersonal.* TO 'personal'@'%';

SHOW GRANTS FOR 'personal'@'localhost';
SHOW GRANTS FOR 'personal'@'%';

/*         USUARIO admin        */

CREATE USER IF NOT EXISTS 'admin'@'localhost' IDENTIFIED BY 'Admin123';

GRANT ALL PRIVILEGES ON *.* TO 'admin'@'localhost';


CREATE USER IF NOT EXISTS 'admin'@'%' IDENTIFIED BY 'Admin123';

GRANT ALL PRIVILEGES ON *.* TO 'admin'@'%';

SHOW GRANTS FOR 'admin'@'localhost';
SHOW GRANTS FOR 'admin'@'%';

/*        USUARIO auditor        */

CREATE USER IF NOT EXISTS 'auditor'@'localhost' IDENTIFIED BY 'Auditor123';

GRANT SELECT ON ControlPersonal.* TO 'auditor'@'localhost';


CREATE USER IF NOT EXISTS 'auditor'@'%' IDENTIFIED BY 'Auditor123';

GRANT SELECT ON ControlPersonal.* TO 'auditor'@'%';

SHOW GRANTS FOR 'auditor'@'localhost';
SHOW GRANTS FOR 'auditor'@'%';

/*        USUARIO backup       */

CREATE USER IF NOT EXISTS 'backup'@'localhost' IDENTIFIED BY 'Backup123';

GRANT INSERT, ALTER, REFERENCES, DROP, EVENT, LOCK TABLES, SELECT, SHOW VIEW ON ControlPersonal.* TO 'backup'@'localhost';

GRANT PROCESS ON *.* TO 'backup'@'localhost';

SHOW GRANTS FOR 'backup'@'localhost';


-- SUBCONSULTAS

USE ControlPersonal;

-- ▪ Muestre los sueldos que están por debajo del sueldo promedio de la tabla puesto.

SELECT SueldoBase FROM Puesto WHERE SueldoBase < (SELECT AVG(SueldoBase) FROM Puesto);

-- ▪ Muestre todos los puestos cuyo sueldo sea menor al sueldo más alto de los puestos que inician con "Administrador%"

SELECT NombrePuesto, SueldoBase FROM Puesto WHERE SueldoBase < (SELECT MAX(SueldoBase) FROM Puesto WHERE NombrePuesto LIKE 'Administrador%');

-- ▪ Muestre nombre y apellido de los empleados que iniciaron labores en el mes de octubre (sin importar el año).

SELECT Nombres, Apellidos FROM Personal WHERE CodPersona IN (SELECT CodPersona FROM Asigna WHERE MONTH(FechainicioLab) = 10);

UPDATE Asigna SET FechainicioLab = '2025-10-15' WHERE CodigoAsigna = 1;


-- VISTAS

CREATE VIEW PersonalPuesto AS SELECT Personal.Nombres, Personal.Apellidos, Puesto.NombrePuesto, Puesto.SueldoBase FROM Personal
INNER JOIN Asigna ON Personal.CodPersona = Asigna.CodPersona
INNER JOIN Puesto ON Asigna.CodPuesto = Puesto.CodPuesto;

SELECT * FROM PersonalPuesto;

-- FUNCIONES Y PROCEDIMIENTOS

-- ● Crear una función con el nombre "fnbono" que reciba un parámetro y calcule el 15% del valor recibido.

DROP FUNCTION IF EXISTS fnbono;
DELIMITER $$ 
CREATE FUNCTION fnbono(valor DECIMAL(6,2)) RETURNS DECIMAL(6,2) DETERMINISTIC
BEGIN
    RETURN valor * 0.15;
END;
$$

SELECT fnbono(5000);

-- ● Crear un procedimiento que permita insertar registros en la tabla puestos, para el campo bono utilice la función "fnbono".

DROP PROCEDURE IF EXISTS InsertarPuesto;
DELIMITER $$
CREATE PROCEDURE InsertarPuesto(
    IN varCodPuesto INT,
    IN varNombrePuesto VARCHAR(45),
    IN varDescrip VARCHAR(45),
    IN varSueldoBase DECIMAL(6,2),
    IN varBonificacion DECIMAL(6,2)
)
BEGIN
    INSERT INTO Puesto
    VALUES (varCodPuesto,
        varNombrePuesto,
        varDescrip,
        varSueldoBase,
        fnbono(varSueldoBase),
        varBonificacion);
END;
$$

-- ● El procedimiento debe realizar un INSERT into tabla VALUES(varablecodPuesto,...,...,varSueldobase,fnbono(varSueldobase),varBonificación)

CALL InsertarPuesto(6, 'Asistente', 'Apoyo administrativo', 4000.00,300.00);

SELECT * FROM Puesto;

-- TRIGGERS

-- ●Crear un trigger que permita llevar una bitácora de quien elimina registros de la tabla "Personal".

DROP TABLE IF EXISTS BitacoraElimina;
CREATE TABLE BitacoraElimina (
	idReg INT PRIMARY KEY NOT NULL AUTO_INCREMENT,
    CodPersonaOld INT NOT NULL,
    FechaHoraEliminacion DATETIME NOT NULL,
    UsuarioEliminacion VARCHAR(100) NOT NULL
);

-- ●Datos a registrar en la tabla bitacora: CodPersona, fecha/hora de eliminación, usuario que lo eliminó.

DROP TRIGGER IF EXISTS tr_bitacora_personal;
DELIMITER $$
CREATE TRIGGER tr_bitacora_personal AFTER DELETE ON Personal FOR EACH ROW
BEGIN
    INSERT INTO BitacoraElimina (
        CodPersonaOld,
        FechaHoraEliminacion,
        UsuarioEliminacion)
    VALUES (OLD.CodPersona, NOW(), USER());
END;
$$

DELETE FROM Asigna WHERE CodPersona = 5;
DELETE FROM Personal WHERE CodPersona = 5;

SELECT * FROM BitacoraElimina;