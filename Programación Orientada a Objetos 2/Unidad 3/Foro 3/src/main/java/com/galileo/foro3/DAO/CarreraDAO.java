
package com.galileo.foro3.DAO;

import com.galileo.foro3.Conexion;
import com.galileo.foro3.modelos.Carrera;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CarreraDAO {

    public void insertarCarrera(Carrera carrera) {

        String sql = "INSERT INTO Carrera (nombre) " +
                "SELECT ? WHERE NOT EXISTS " +
                "(SELECT 1 FROM Carrera WHERE nombre = ?)";

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                return;
            }

            try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {

                pstmt.setString(1, carrera.getNombre());
                pstmt.setString(2, carrera.getNombre());

                int filas = pstmt.executeUpdate();

                if (filas > 0) {
                    System.out.println("Carrera guardada: " + carrera.getNombre());
                } else {
                    System.out.println("La carrera ya existe: " + carrera.getNombre());
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al guardar carrera: " + e.getMessage());
        }
    }
}
