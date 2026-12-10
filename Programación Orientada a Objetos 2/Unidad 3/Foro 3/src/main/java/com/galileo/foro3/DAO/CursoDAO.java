
package com.galileo.foro3.DAO;

import com.galileo.foro3.Conexion;
import com.galileo.foro3.modelos.Curso;
import com.galileo.foro3.modelos.Carrera;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CursoDAO {

    public void insertarCurso(Curso curso, Carrera carrera) {

        String consultaCarrera =
                "SELECT id_carrera FROM Carrera WHERE nombre = ?";

        String insertarCurso = "INSERT OR IGNORE INTO Curso " +
                "(codCurso, nombre, descripcion, creditos, identificacion, id_carrera) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        Connection conexion = Conexion.conectar();

        if (conexion == null) {
            return;
        }

        try (conexion) {

            int idCarrera;

            try (PreparedStatement pstmt =
                         conexion.prepareStatement(consultaCarrera)) {

                pstmt.setString(1, carrera.getNombre());

                try (ResultSet resultado = pstmt.executeQuery()) {

                    if (!resultado.next()) {
                        System.out.println("No se encontró la carrera.");
                        return;
                    }

                    idCarrera = resultado.getInt("id_carrera");
                }
            }

            try (PreparedStatement pstmt =
                         conexion.prepareStatement(insertarCurso)) {

                pstmt.setString(1, curso.getCodCurso());
                pstmt.setString(2, curso.getNombre());
                pstmt.setString(3, curso.getDescripcion());
                pstmt.setInt(4, curso.getCreditos());
                pstmt.setString(5, curso.getProfesor().getIdentificacion());
                pstmt.setInt(6, idCarrera);

                int filas = pstmt.executeUpdate();

                if (filas > 0) {
                    System.out.println("Curso guardado: " + curso.getNombre());
                } else {
                    System.out.println("El curso ya existe: " + curso.getNombre());
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al guardar curso: " + e.getMessage());
        }
    }
}
