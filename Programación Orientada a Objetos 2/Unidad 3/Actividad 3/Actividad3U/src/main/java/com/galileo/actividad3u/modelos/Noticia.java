package com.galileo.actividad3u.modelos;

import java.time.LocalDate;

public class Noticia {

    private int idNoticia;
    private String titulo;
    private String autor;
    private LocalDate fecha;
    private String tema;
    private String contenido;

    public Noticia(int idNoticia, String titulo, String autor,
                   LocalDate fecha, String tema, String contenido) {
        this.idNoticia = idNoticia;
        this.titulo = titulo;
        this.autor = autor;
        this.fecha = fecha;
        this.tema = tema;
        this.contenido = contenido;
    }

    public int getIdNoticia() {
        return idNoticia;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getTema() {
        return tema;
    }

    public String getContenido() {
        return contenido;
    }
}