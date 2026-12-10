package com.galileo.foro3;

import com.galileo.foro3.DAO.*;
import com.galileo.foro3.modelos.*;
import com.galileo.foro3.controladores.*;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class Application extends javafx.application.Application {

    Stage portalStage;

    private Carrera carrera;
    private Estudiante estudiante;

    @Override
    public void start(Stage stage) throws IOException {

        cargarDatos();

        this.portalStage = stage;

        FXMLLoader fxmlLoader = new FXMLLoader(
                Application.class.getResource("portal_estudiantes.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load(), 600, 400);

        stage.setTitle("Portal de estudiantes");
        stage.setScene(scene);

        PortalControlador pc = fxmlLoader.getController();
        pc.setMain(this);

        stage.show();
    }

    public void cargarCursosDisponibles() throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                Application.class.getResource("cursos_disponibles.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load(), 750, 400);

        Stage cursosDisponiblesStage = new Stage();

        cursosDisponiblesStage.setTitle("Cursos disponibles");
        cursosDisponiblesStage.setScene(scene);

        CursosDisponiblesControlador cdc = fxmlLoader.getController();
        cdc.setMain(this);

        cursosDisponiblesStage.initOwner(portalStage);
        cursosDisponiblesStage.initModality(Modality.APPLICATION_MODAL);

        cursosDisponiblesStage.show();
    }

    public void cargarCursosAsignados() throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                Application.class.getResource("cursos_asignados.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load(), 600, 400);

        Stage cursosAsignadosStage = new Stage();

        cursosAsignadosStage.setTitle("Cursos asignados");
        cursosAsignadosStage.setScene(scene);

        CursosAsignadosControlador cad = fxmlLoader.getController();
        cad.setMain(this);

        cursosAsignadosStage.initOwner(portalStage);
        cursosAsignadosStage.initModality(Modality.APPLICATION_MODAL);

        cursosAsignadosStage.show();
    }

    public void cargarCursosRetirados() throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                Application.class.getResource("cursos_retirados.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load(), 600, 400);

        Stage cursosRetiradosStage = new Stage();

        cursosRetiradosStage.setTitle("Cursos retirados");
        cursosRetiradosStage.setScene(scene);

        CursosRetiradosControlador crc = fxmlLoader.getController();
        crc.setMain(this);

        cursosRetiradosStage.initOwner(portalStage);
        cursosRetiradosStage.initModality(Modality.APPLICATION_MODAL);

        cursosRetiradosStage.show();
    }

    public void abrirRetirarCursos(Curso curso, Runnable alRetirar) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("confirmar_retiro.fxml")
            );

            Parent root = loader.load();

            RetiroControlador controlador = loader.getController();

            controlador.setMain(this, curso, alRetirar);

            Stage stage = new Stage();

            stage.initModality(Modality.APPLICATION_MODAL);
            stage.initOwner(portalStage);

            stage.setTitle("Confirmar retiro");
            stage.setScene(new Scene(root));

            stage.showAndWait();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void cargarDatos() {

        // CREAR ESTUDIANTE

        estudiante = new Estudiante("Pedro González", "20260001");

        EstudianteDAO estudianteDAO = new EstudianteDAO();
        estudianteDAO.insertarEstudiante(estudiante);

        // CREAR PROFESORES

        Profesor profesor1 = new Profesor(
                "Carlos López", "P001", "Programación"
        );

        Profesor profesor2 = new Profesor(
                "María García", "P002", "Matemática"
        );

        Profesor profesor3 = new Profesor(
                "Juan Pérez", "P003", "Bases de Datos"
        );

        Profesor profesor4 = new Profesor(
                "Ana Martínez", "P004", "Estructuras de Datos"
        );

        Profesor profesor5 = new Profesor(
                "Luis Rodríguez", "P005", "Sistemas Operativos"
        );

        Profesor profesor6 = new Profesor(
                "Sofía Hernández", "P006", "Redes"
        );

        // GUARDAR PROFESORES

        ProfesorDAO profesorDAO = new ProfesorDAO();

        profesorDAO.insertarProfesor(profesor1);
        profesorDAO.insertarProfesor(profesor2);
        profesorDAO.insertarProfesor(profesor3);
        profesorDAO.insertarProfesor(profesor4);
        profesorDAO.insertarProfesor(profesor5);
        profesorDAO.insertarProfesor(profesor6);

        // CREAR CARRERA

        carrera = new Carrera("Ingeniería en Sistemas");

        CarreraDAO carreraDAO = new CarreraDAO();
        carreraDAO.insertarCarrera(carrera);

        // CREAR CURSOS

        Curso matematica1 = new Curso(
                "MAT101",
                "Matemática 1",
                "Fundamentos de matemática.",
                4,
                profesor2
        );

        matematica1.agregarHorario(
                new Horario("Lunes", "08:00", "10:00")
        );

        matematica1.agregarHorario(
                new Horario("Martes", "14:00", "16:00")
        );

        Curso programacion1 = new Curso(
                "PROG101",
                "Programación 1",
                "Introducción a la programación.",
                5,
                profesor1
        );

        programacion1.agregarHorario(
                new Horario("Lunes", "09:00", "11:00")
        );

        programacion1.agregarHorario(
                new Horario("Miércoles", "14:00", "16:00")
        );

        Curso matematica2 = new Curso(
                "MAT201",
                "Matemática 2",
                "Continuación de Matemática 1.",
                4,
                profesor2
        );

        matematica2.agregarHorario(
                new Horario("Martes", "08:00", "10:00")
        );

        matematica2.agregarHorario(
                new Horario("Jueves", "14:00", "16:00")
        );

        Curso programacion2 = new Curso(
                "PROG201",
                "Programación 2",
                "Programación orientada a objetos.",
                5,
                profesor1
        );

        programacion2.agregarHorario(
                new Horario("Martes", "09:00", "11:00")
        );

        programacion2.agregarHorario(
                new Horario("Viernes", "14:00", "16:00")
        );

        Curso basesDatos = new Curso(
                "BD101",
                "Bases de Datos",
                "Fundamentos de bases de datos.",
                4,
                profesor3
        );

        basesDatos.agregarHorario(
                new Horario("Lunes", "10:00", "12:00")
        );

        basesDatos.agregarHorario(
                new Horario("Martes", "14:00", "16:00")
        );

        Curso estructurasDatos = new Curso(
                "ED101",
                "Estructuras de Datos",
                "Estructuras y manejo de datos.",
                5,
                profesor4
        );

        estructurasDatos.agregarHorario(
                new Horario("Miércoles", "08:00", "10:00")
        );

        estructurasDatos.agregarHorario(
                new Horario("Viernes", "10:00", "12:00")
        );

        Curso sistemasOperativos = new Curso(
                "SO101",
                "Sistemas Operativos",
                "Fundamentos de sistemas operativos.",
                4,
                profesor5
        );

        sistemasOperativos.agregarHorario(
                new Horario("Miércoles", "09:00", "11:00")
        );

        sistemasOperativos.agregarHorario(
                new Horario("Jueves", "14:00", "16:00")
        );

        Curso redes = new Curso(
                "RED101",
                "Redes de Computadoras",
                "Fundamentos de redes.",
                4,
                profesor6
        );

        redes.agregarHorario(
                new Horario("Jueves", "08:00", "10:00")
        );

        redes.agregarHorario(
                new Horario("Viernes", "14:00", "16:00")
        );

        Curso ingenieriaSoftware = new Curso(
                "IS101",
                "Ingeniería de Software",
                "Principios de desarrollo de software.",
                4,
                profesor1
        );

        ingenieriaSoftware.agregarHorario(
                new Horario("Lunes", "14:00", "16:00")
        );

        ingenieriaSoftware.agregarHorario(
                new Horario("Miércoles", "16:00", "18:00")
        );

        Curso analisisSistemas = new Curso(
                "ADS101",
                "Análisis y Diseño de Sistemas",
                "Análisis y diseño de sistemas informáticos.",
                4,
                profesor3
        );

        analisisSistemas.agregarHorario(
                new Horario("Martes", "16:00", "18:00")
        );

        analisisSistemas.agregarHorario(
                new Horario("Jueves", "16:00", "18:00")
        );

        // AGREGAR CURSOS A LA CARRERA

        carrera.agregarCurso(matematica1);
        carrera.agregarCurso(programacion1);
        carrera.agregarCurso(matematica2);
        carrera.agregarCurso(programacion2);
        carrera.agregarCurso(basesDatos);
        carrera.agregarCurso(estructurasDatos);
        carrera.agregarCurso(sistemasOperativos);
        carrera.agregarCurso(redes);
        carrera.agregarCurso(ingenieriaSoftware);
        carrera.agregarCurso(analisisSistemas);

        // GUARDAR CURSOS

        CursoDAO cursoDAO = new CursoDAO();

        for (Curso curso : carrera.getCursos()) {
            cursoDAO.insertarCurso(curso, carrera);
        }

        // GUARDAR HORARIOS

        HorarioDAO horarioDAO = new HorarioDAO();

        for (Curso curso : carrera.getCursos()) {

            for (Horario horario : curso.getHorarios()) {

                horarioDAO.insertarHorario(
                        curso.getCodCurso(),
                        horario
                );
            }
        }

        // RECUPERAR ASIGNACIONES Y RETIROS DESDE SQLITE

        AsignacionDAO asignacionDAO = new AsignacionDAO();

        asignacionDAO.cargarAsignaciones(estudiante, carrera);

        System.out.println("Datos iniciales cargados correctamente.");
    }

    public Carrera getCarrera() {
        return carrera;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }
}
