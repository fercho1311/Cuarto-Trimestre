package com.galileo.foro3.DAO;

import com.galileo.foro3.Conexion;
import com.galileo.foro3.modelos.Estudiante;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EstudianteDAO {

    public void insertarEstudiante(Estudiante estudiante) {

        String sql = "INSERT OR IGNORE INTO Estudiante " +
                "(carnet, nombre) VALUES (?, ?)";

        Connection conexion = Conexion.conectar();

        if (conexion == null) {
            return;
        }

        try (conexion;
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            pstmt.setString(1, estudiante.getCarnet());
            pstmt.setString(2, estudiante.getNombre());

            int filas = pstmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Estudiante guardado: " + estudiante.getNombre());
            } else {
                System.out.println("El estudiante ya existe: " + estudiante.getNombre());
            }

        } catch (SQLException e) {
            System.out.println("Error al guardar estudiante: " + e.getMessage());
        }
    }
}
