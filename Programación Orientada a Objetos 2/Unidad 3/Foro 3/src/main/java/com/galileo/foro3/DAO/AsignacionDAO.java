
package com.galileo.foro3.DAO;

import com.galileo.foro3.Conexion;
import com.galileo.foro3.modelos.Carrera;
import com.galileo.foro3.modelos.Curso;
import com.galileo.foro3.modelos.Estudiante;
import com.galileo.foro3.modelos.Horario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AsignacionDAO {

    public boolean registrarAsignacion(String carnet, String codCurso, int idHorario) {

        String sql = "INSERT INTO Asignacion " +
                "(carnet, codCurso, id_horario, estado) " +
                "VALUES (?, ?, ?, 'ASIGNADO')";

        Connection conexion = Conexion.conectar();

        if (conexion == null) {
            return false;
        }

        try (conexion;
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            pstmt.setString(1, carnet);
            pstmt.setString(2, codCurso);
            pstmt.setInt(3, idHorario);

            int filas = pstmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Asignación guardada: " + codCurso);
                return true;
            }

            return false;

        } catch (SQLException e) {
            System.out.println("Error al guardar asignación: " + e.getMessage());
            return false;
        }
    }

    public boolean registrarRetiro(String carnet, String codCurso) {

        String sql = "UPDATE Asignacion SET estado = 'RETIRADO' " +
                "WHERE carnet = ? AND codCurso = ? AND estado = 'ASIGNADO'";

        Connection conexion = Conexion.conectar();

        if (conexion == null) {
            return false;
        }

        try (conexion;
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            pstmt.setString(1, carnet);
            pstmt.setString(2, codCurso);

            int filas = pstmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Retiro guardado: " + codCurso);
                return true;
            }

            System.out.println("No se encontró una asignación activa para retirar.");
            return false;

        } catch (SQLException e) {
            System.out.println("Error al guardar retiro: " + e.getMessage());
            return false;
        }
    }

    public void cargarAsignaciones(Estudiante estudiante, Carrera carrera) {

        String sql = "SELECT a.codCurso, h.dia, h.horaInicio, " +
                "h.horaFin, a.estado " +
                "FROM Asignacion a " +
                "INNER JOIN Horario h ON a.id_horario = h.id_horario " +
                "WHERE a.carnet = ?";

        Connection conexion = Conexion.conectar();

        if (conexion == null) {
            return;
        }

        try (conexion;
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            pstmt.setString(1, estudiante.getCarnet());

            try (ResultSet resultado = pstmt.executeQuery()) {

                while (resultado.next()) {

                    String codCurso = resultado.getString("codCurso");
                    String dia = resultado.getString("dia");
                    String horaInicio = resultado.getString("horaInicio");
                    String horaFin = resultado.getString("horaFin");
                    String estado = resultado.getString("estado");

                    Curso cursoEncontrado = null;
                    Horario horarioEncontrado = null;

                    for (Curso curso : carrera.getCursos()) {

                        if (curso.getCodCurso().equals(codCurso)) {

                            cursoEncontrado = curso;

                            for (Horario horario : curso.getHorarios()) {

                                if (horario.getDia().equals(dia)
                                        && horario.getHoraInicio().equals(horaInicio)
                                        && horario.getHoraFin().equals(horaFin)) {

                                    horarioEncontrado = horario;
                                    break;
                                }
                            }

                            break;
                        }
                    }

                    if (cursoEncontrado == null || horarioEncontrado == null) {
                        System.out.println("No se encontró el curso o su horario: " + codCurso);
                        continue;
                    }

                    if ("ASIGNADO".equals(estado)) {

                        estudiante.asignarCurso(cursoEncontrado, horarioEncontrado);

                    } else if ("RETIRADO".equals(estado)) {

                        estudiante.restaurarCursoRetirado(cursoEncontrado, horarioEncontrado);
                    }
                }
            }

            System.out.println("Asignaciones recuperadas desde SQLite.");

        } catch (SQLException e) {
            System.out.println("Error al recuperar asignaciones: " + e.getMessage());
        }
    }
}
