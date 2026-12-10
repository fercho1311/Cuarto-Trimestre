package com.galileo.encuesta;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexion {

    private static final Path RUTA_DB = Path.of("..", "encuesta.db");

    public static Connection conectar() throws SQLException {

        Path ruta = RUTA_DB.toAbsolutePath().normalize();

        System.out.println("BASE DE DATOS UTILIZADA: " + ruta);
        if (!Files.exists(ruta)) {
            throw new SQLException(
                    "No se encontró la base de datos en: " + ruta
            );
        }

        Connection conexion = DriverManager.getConnection(
                "jdbc:sqlite:" + ruta
        );

        try {
            // Activar las claves foráneas para esta conexión
            try (Statement sentencia = conexion.createStatement()) {
                sentencia.execute("PRAGMA foreign_keys = ON");
            }

            return conexion;

        } catch (SQLException e) {
            conexion.close();
            throw e;
        }
    }
}