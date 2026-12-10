create database ControlPersonal;

use ControlPersonal;

drop table if exists Personal;
create table Personal(
	CodPersona int primary key not null,
    DPI varchar(15),
    Nombres varchar(45),
    Apellidos varchar(45),
    FechaNacimiento date,
    Direccion varchar(45),
    CorreoE varchar(45)
);

drop table if exists Puesto;
create table Puesto(
	CodPuesto int primary key not null,
    NombrePuesto varchar(45),
    Descrip varchar(45),
    SueldoBase dec(6,2),
    Bono dec(6,2),
    Bonificacion dec(6,2)
);

drop table if exists Departamento;
create table Departamento(
	CodDepto int primary key not null,
    NombreDepto varchar(45),
    Descripcion varchar(45),
    CanEmpleados int
);


drop table if exists Asigna;
create table Asigna(
    CodigoAsigna int not null primary key,
    CodPersona int not null,
    CodDepto int not null,
    CodPuesto int not null,
    FechaAsigna date,
    FechainicioLab date,
    FechfinLab date,

    index(CodPersona),
    foreign key(CodPersona) references Personal(CodPersona),

    index(CodDepto),
    foreign key(CodDepto) references Departamento(CodDepto),

    INDEX(CodPuesto),
    foreign key(CodPuesto) references Puesto(CodPuesto)
);

