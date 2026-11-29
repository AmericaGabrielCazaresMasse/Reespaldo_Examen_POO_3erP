package com.example.examen_3erp_poo.Vista;

import java.io.File;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

/**
 * Esta clase es la vista del estacionamiento.
 * Solo muestra cosas en pantalla y pide datos al usuario.
 * No sabe cómo funciona el estacionamiento, eso lo hace el controlador.
 *
 * @author Cazares Masse América Gabriel
 * @version 28.11.2026
 */
public class VistaEstacionamiento {

    private Stage ventana;
    private TextField txtPlacas;
    private TextArea txtSalida;
    private Button btnCargar, btnMostrar, btnBuscar, btnRetirar, btnGuardar;

    public VistaEstacionamiento(Stage ventana) {
        this.ventana = ventana;
        crearVentana();
    }

    // Crea la ventana con el título, los campos de texto y los botones
    private void crearVentana() {
        Label lblTitulo = new Label("Estacionamiento - 10 cajones (1 al 10)");
        Label lblPlacas = new Label("Placas del vehículo:");

        txtPlacas = new TextField();
        txtPlacas.setPromptText("Escribe las placas, ej. ABC123");

        txtSalida = new TextArea();
        txtSalida.setEditable(false);
        txtSalida.setWrapText(true);
        txtSalida.setPrefRowCount(14);
        txtSalida.setText("Para cargar vehículos desde un archivo .txt usa el botón 'Cargar Archivo'\n"
                + "Formato por línea: TIPO;PLACAS;MARCA;MODELO;CAJON   " +
                "(ej. AUTOMOVIL;ABC123;Toyota;Corolla;3)");

        btnCargar = new Button("Cargar archivo");
        btnMostrar = new Button("Mostrar vehículos");
        btnBuscar = new Button("Buscar");
        btnRetirar = new Button("Retirar");
        btnGuardar = new Button("Guardar archivo");

        HBox filaBotones = new HBox();
        filaBotones.setSpacing(8);
        filaBotones.getChildren().add(btnCargar);
        filaBotones.getChildren().add(btnMostrar);
        filaBotones.getChildren().add(btnBuscar);
        filaBotones.getChildren().add(btnRetirar);
        filaBotones.getChildren().add(btnGuardar);

        VBox contenedor = new VBox();
        contenedor.setSpacing(10);
        contenedor.getChildren().add(lblTitulo);
        contenedor.getChildren().add(lblPlacas);
        contenedor.getChildren().add(txtPlacas);
        contenedor.getChildren().add(txtSalida);
        contenedor.getChildren().add(filaBotones);
        contenedor.setPadding(new Insets(15));

        Scene escena = new Scene(contenedor, 620, 480);
        ventana.setTitle("Estacionamiento - POO Tercer Parcial");
        ventana.setScene(escena);
    }

    public void mostrar() {
        ventana.show();
    }

    public Button getBtnCargar() {
        return btnCargar;
    }

    public Button getBtnMostrar() {
        return btnMostrar;
    }

    public Button getBtnBuscar() {
        return btnBuscar;
    }

    public Button getBtnRetirar() {
        return btnRetirar;
    }

    public Button getBtnGuardar() {
        return btnGuardar;
    }

    public String getPlacas() {
        return txtPlacas.getText().trim();
    }

    // Abre una ventana para elegir el archivo .txt del que se van a cargar los vehículos
    public File pedirArchivoParaCargar() {
        FileChooser selectorArchivo = new FileChooser();
        selectorArchivo.setTitle("Cargar archivo de vehículos");
        selectorArchivo.getExtensionFilters().add(new FileChooser.ExtensionFilter("Archivos de texto", "*.txt"));
        return selectorArchivo.showOpenDialog(ventana);
    }

    // Abre una ventana para elegir donde se va a guardar el archivo .txt con los vehículos
    public File pedirArchivoParaGuardar() {
        FileChooser selectorArchivo = new FileChooser();
        selectorArchivo.setTitle("Guardar archivo de vehículos");
        selectorArchivo.setInitialFileName("vehiculos_guardados.txt");
        selectorArchivo.getExtensionFilters().add(new FileChooser.ExtensionFilter("Archivos de texto", "*.txt"));
        return selectorArchivo.showSaveDialog(ventana);
    }

    public void mostrarMensaje(String mensaje) {
        txtSalida.setText(mensaje);
    }
}
