package com.galileo.resultados.modelos;

import java.time.LocalDate;

public class Respuesta {

    private String pregunta;
    private Integer respuesta;
    private LocalDate fecha;

    public Respuesta(String pregunta, Integer respuesta, LocalDate fecha) {
        this.pregunta = pregunta;
        this.respuesta = respuesta;
        this.fecha = fecha;
    }

    public String getPregunta() {
        return pregunta;
    }

    public void setPregunta(String pregunta) {
        this.pregunta = pregunta;
    }

    public Integer getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(Integer respuesta) {
        this.respuesta = respuesta;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

}
