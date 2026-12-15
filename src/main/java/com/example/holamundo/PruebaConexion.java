package com.example.holamundo;

import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {

    public static void main(String[] args) {

        try (Connection conexion = ConexionBD.conectar()) {

            System.out.println("Conexión exitosa a MySQL");

            System.out.println(
                    "Motor: " +
                            conexion.getMetaData().getDatabaseProductName()
            );

            System.out.println(
                    "Versión del servidor: " +
                            conexion.getMetaData().getDatabaseProductVersion()
            );

            System.out.println(
                    "Versión del JDBC: " +
                            conexion.getMetaData().getDriverVersion()
            );

        } catch (SQLException e) {

            System.out.println("Error de conexión");
            System.out.println(e.getMessage());
        }
    }
}
