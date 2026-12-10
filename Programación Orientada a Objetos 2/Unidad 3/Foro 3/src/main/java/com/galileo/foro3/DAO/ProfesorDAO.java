package com.galileo.foro3.DAO;

import com.galileo.foro3.Conexion;
import com.galileo.foro3.modelos.Profesor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ProfesorDAO {

    public void insertarProfesor(Profesor profesor) {

        String sql = "INSERT OR IGNORE INTO Profesor " +
                "(identificacion, nombre, especialidad) " +
                "VALUES (?, ?, ?)";

        Connection conexion = Conexion.conectar();

        if (conexion == null) {
            return;
        }

        try (conexion;
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            pstmt.setString(1, profesor.getIdentificacion());
            pstmt.setString(2, profesor.getNombre());
            pstmt.setString(3, profesor.getEspecialidad());

            int filas = pstmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Profesor guardado: " + profesor.getNombre());
            } else {
                System.out.println("El profesor ya existe: " + profesor.getNombre());
            }

        } catch (SQLException e) {
            System.out.println("Error al guardar profesor: " + e.getMessage());
        }
    }
}
