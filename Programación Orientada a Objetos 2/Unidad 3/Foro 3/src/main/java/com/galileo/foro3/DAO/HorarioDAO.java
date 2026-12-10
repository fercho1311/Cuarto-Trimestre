package com.galileo.foro3.DAO;

import com.galileo.foro3.Conexion;
import com.galileo.foro3.modelos.Horario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class HorarioDAO {

    public void insertarHorario(String codCurso, Horario horario) {

        String sql = "INSERT OR IGNORE INTO Horario " +
                "(codCurso, dia, horaInicio, horaFin) " +
                "VALUES (?, ?, ?, ?)";

        Connection conexion = Conexion.conectar();

        if (conexion == null) {
            return;
        }

        try (conexion;
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            pstmt.setString(1, codCurso);
            pstmt.setString(2, horario.getDia());
            pstmt.setString(3, horario.getHoraInicio());
            pstmt.setString(4, horario.getHoraFin());

            int filas = pstmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Horario guardado: " + codCurso +
                        " - " + horario.getDia());
            } else {
                System.out.println("El horario ya existe: " + codCurso +
                        " - " + horario.getDia());
            }

        } catch (SQLException e) {
            System.out.println("Error al guardar horario: " + e.getMessage());
        }
    }

    public int obtenerIdHorario(String codCurso, Horario horario) {

        String sql = "SELECT id_horario FROM Horario " +
                "WHERE codCurso = ? AND dia = ? " +
                "AND horaInicio = ? AND horaFin = ?";

        Connection conexion = Conexion.conectar();

        if (conexion == null) {
            return -1;
        }

        try (conexion;
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            pstmt.setString(1, codCurso);
            pstmt.setString(2, horario.getDia());
            pstmt.setString(3, horario.getHoraInicio());
            pstmt.setString(4, horario.getHoraFin());

            try (ResultSet resultado = pstmt.executeQuery()) {

                if (resultado.next()) {
                    return resultado.getInt("id_horario");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar horario: " + e.getMessage());
        }

        return -1;
    }
}
