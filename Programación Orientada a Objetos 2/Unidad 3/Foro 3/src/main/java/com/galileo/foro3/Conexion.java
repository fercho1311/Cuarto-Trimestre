package com.galileo.foro3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexion {

    private static final String URL = "jdbc:sqlite:Foro3.db";

    public static Connection conectar() {

        Connection conexion = null;

        try {

            conexion = DriverManager.getConnection(URL);

            try (Statement statement = conexion.createStatement()) {
                statement.execute("PRAGMA foreign_keys = ON");
            }

            System.out.println("Conexión exitosa con SQLite.");
            System.out.println("Claves foráneas activadas.");

        } catch (SQLException e) {

            System.out.println("Error al conectar con SQLite: " + e.getMessage());

            if (conexion != null) {
                try {
                    conexion.close();
                } catch (SQLException ex) {
                    System.out.println("Error al cerrar conexión: " + ex.getMessage());
                }
            }

            conexion = null;
        }

        return conexion;
    }
}
