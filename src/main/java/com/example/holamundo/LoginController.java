package com.example.holamundo;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;

import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.io.IOException;

public class LoginController {

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblMensaje;


    @FXML
    private void ingresar() {

        String usuario = txtUsuario.getText();
        String password = txtPassword.getText();

        if (usuario.isBlank() || password.isBlank()) {
            lblMensaje.setText(
                    "Debe ingresar usuario y contraseña"
            );
            return;
        }

        String sql = """
                SELECT id FROM usuarios
                WHERE usuario = ?
                AND password = ?
                """;
        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement consulta =
                        conexion.prepareStatement(sql)
        ) {
            consulta.setString(1, usuario);
            consulta.setString(2, password);

            try (ResultSet resultado = consulta.executeQuery()) {
                if (resultado.next()) {
                    abrirCatalogo();
                } else {
                    lblMensaje.setText(
                            "Usuario o contraseña incorrectos"
                    );
                }
            }

        } catch (SQLException e) {

            lblMensaje.setText(
                    "Error de conexión con MySQL"
            );

            System.out.println(e.getMessage());
        }
    }


    @FXML
    private void limpiar() {
        txtUsuario.clear();
        txtPassword.clear();
        lblMensaje.setText("");
        txtUsuario.requestFocus();
    }


    private void abrirCatalogo() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("hello-view.fxml")
            );

            Scene escena = new Scene(
                    loader.load(), 800, 500
            );

            Stage ventana = (Stage)
                    txtUsuario.getScene().getWindow();

            ventana.setTitle("Catálogo de videojuegos");
            ventana.setScene(escena);
            ventana.centerOnScreen();

        } catch (IOException e) {

            lblMensaje.setText(
                    "Error al abrir el catálogo"
            );
            System.out.println(e.getMessage());
        }
    }
}