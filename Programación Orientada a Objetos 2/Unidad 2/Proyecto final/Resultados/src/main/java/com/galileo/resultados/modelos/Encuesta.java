package com.galileo.resultados.modelos;

import java.time.LocalDate;
import java.util.List;

public class Encuesta {

    private List<Respuesta> respuestas;
    private String comentario;
    private LocalDate fecha;

    public Encuesta(List<Respuesta> respuestas, String comentario, LocalDate fecha) {
        this.respuestas = respuestas;
        this.comentario = comentario;
        this.fecha = fecha;
    }

    public List<Respuesta> getRespuestas() {
        return respuestas;
    }

    public void setRespuestas(List<Respuesta> respuestas) {
        this.respuestas = respuestas;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}
