package com.example.holamundo;
import javafx.fxml.FXML;

import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;

import javafx.scene.control.cell.PropertyValueFactory;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HelloController {

    @FXML
    private TableView<Videojuego> tablaVideojuegos;

    @FXML
    private TableColumn<Videojuego, Integer> colId;

    @FXML
    private TableColumn<Videojuego, String> colNombre;

    @FXML
    private TableColumn<Videojuego, String> colGenero;

    @FXML
    private TableColumn<Videojuego, String> colPlataforma;

    @FXML
    private TableColumn<Videojuego, Integer> colAnio;

    @FXML
    private TableColumn<Videojuego, Double> colPrecio;

    @FXML
    private Label resultado;


    @FXML
    private void initialize() {

        colId.setCellValueFactory(
                new PropertyValueFactory<>("id"));

        colNombre.setCellValueFactory(
                new PropertyValueFactory<>("nombre"));

        colGenero.setCellValueFactory(
                new PropertyValueFactory<>("genero"));

        colPlataforma.setCellValueFactory(
                new PropertyValueFactory<>("plataforma"));

        colAnio.setCellValueFactory(
                new PropertyValueFactory<>("anio"));

        colPrecio.setCellValueFactory(
                new PropertyValueFactory<>("precio"));
    }


    @FXML
    private void cargarVideojuegos() {

        ObservableList<Videojuego> lista =
                FXCollections.observableArrayList();

        String sql = "SELECT * FROM videojuegos ORDER BY id";

        try (
                Connection conexion = ConexionBD.conectar();

                PreparedStatement consulta =
                        conexion.prepareStatement(sql);

                ResultSet registros = consulta.executeQuery()
        ) {

            while (registros.next()) {

                int id = registros.getInt("id");

                String nombre =
                        registros.getString("nombre");

                String genero =
                        registros.getString("genero");

                String plataforma =
                        registros.getString("plataforma");

                int anio = registros.getInt("anio");

                double precio =
                        registros.getDouble("precio");

                Videojuego videojuego = new Videojuego(
                        id,
                        nombre,
                        genero,
                        plataforma,
                        anio,
                        precio
                );

                lista.add(videojuego);
            }

            tablaVideojuegos.setItems(lista);

            resultado.setText(
                    "Videojuegos encontrados: " + lista.size()
            );

        } catch (SQLException e) {

            resultado.setText("Error al consultar la base de datos");

            System.out.println(e.getMessage());
        }
    }
}