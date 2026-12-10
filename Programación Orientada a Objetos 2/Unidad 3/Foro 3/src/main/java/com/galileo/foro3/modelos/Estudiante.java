package com.galileo.foro3.modelos;

import java.util.ArrayList;

public class Estudiante {

    private String nombre;
    private String carnet;

    private ArrayList<Curso> cursosAsignados;
    private ArrayList<Horario> horariosAsignados;

    private ArrayList<Curso> cursosRetirados;
    private ArrayList<Horario> horariosRetirados;

    public Estudiante(String nombre, String carnet) {

        this.nombre = nombre;
        this.carnet = carnet;

        cursosAsignados = new ArrayList<>();
        horariosAsignados = new ArrayList<>();

        cursosRetirados = new ArrayList<>();
        horariosRetirados = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getCarnet() {
        return carnet;
    }

    public ArrayList<Curso> getCursosAsignados() {
        return cursosAsignados;
    }

    public ArrayList<Horario> getHorariosAsignados() {
        return horariosAsignados;
    }

    public ArrayList<Curso> getCursosRetirados() {
        return cursosRetirados;
    }

    public ArrayList<Horario> getHorariosRetirados() {
        return horariosRetirados;
    }

    public boolean cursoEstaAsignado(Curso curso) {
        return cursosAsignados.contains(curso);
    }

    public boolean cursoFueRetirado(Curso curso) {
        return cursosRetirados.contains(curso);
    }

    public boolean existeConflicto(Horario nuevoHorario) {

        for (Horario horarioAsignado : horariosAsignados) {

            if (horarioAsignado.tieneConflicto(nuevoHorario)) {
                return true;
            }
        }

        return false;
    }

    public boolean asignarCurso(Curso curso, Horario horario) {

        if (cursoEstaAsignado(curso) || cursoFueRetirado(curso)) {
            return false;
        }

        if (existeConflicto(horario)) {
            return false;
        }

        cursosAsignados.add(curso);
        horariosAsignados.add(horario);

        return true;
    }

    public boolean retirarCurso(Curso curso) {

        int posicion = cursosAsignados.indexOf(curso);

        if (posicion == -1) {
            return false;
        }

        Horario horario = horariosAsignados.get(posicion);

        cursosAsignados.remove(posicion);
        horariosAsignados.remove(posicion);

        cursosRetirados.add(curso);
        horariosRetirados.add(horario);

        return true;
    }

    public void restaurarCursoRetirado(Curso curso, Horario horario) {

        if (cursoEstaAsignado(curso) || cursoFueRetirado(curso)) {
            return;
        }

        cursosRetirados.add(curso);
        horariosRetirados.add(horario);
    }

    public Horario obtenerHorario(Curso curso) {

        int posicion = cursosAsignados.indexOf(curso);

        if (posicion == -1) {
            return null;
        }

        return horariosAsignados.get(posicion);
    }

    public Horario obtenerHorarioRetirado(Curso curso) {

        int posicion = cursosRetirados.indexOf(curso);

        if (posicion == -1) {
            return null;
        }

        return horariosRetirados.get(posicion);
    }
}
