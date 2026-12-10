package com.galileo.foro3.modelos;

import java.util.ArrayList;

public class Curso {

    private String codCurso;
    private String nombre;
    private String descripcion;
    private int creditos;
    private Profesor profesor;
    private ArrayList<Horario> horarios;

    public Curso(String codCurso, String nombre, String descripcion,
                 int creditos, Profesor profesor) {

        this.codCurso = codCurso;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.creditos = creditos;
        this.profesor = profesor;

        horarios = new ArrayList<>();
    }

    public void agregarHorario(Horario horario) {
        horarios.add(horario);
    }

    public String getCodCurso() {
        return codCurso;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getCreditos() {
        return creditos;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public ArrayList<Horario> getHorarios() {
        return horarios;
    }
}