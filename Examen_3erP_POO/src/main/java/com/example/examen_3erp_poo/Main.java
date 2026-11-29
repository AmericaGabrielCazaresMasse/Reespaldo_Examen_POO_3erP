package com.example.examen_3erp_poo;

import com.example.examen_3erp_poo.Controlador.ControladorEstacionamiento;
import com.example.examen_3erp_poo.Modelo.Estacionamiento;
import com.example.examen_3erp_poo.Vista.VistaEstacionamiento;

import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Esta clase crea el modelo, la vista y el controlador,
 * y ejecuta el controlador para que se muestre la ventana.
 *
 * @author Cazares Masse América Gabriel
 * @version 28.11.2026
 */
public class Main extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    // Crea el modelo, la vista y el controlador, y arranca el programa
    @Override
    public void start(Stage stage) {
        Estacionamiento modelo = new Estacionamiento();
        VistaEstacionamiento vista = new VistaEstacionamiento(stage);
        ControladorEstacionamiento controlador = new ControladorEstacionamiento(modelo, vista);

        controlador.iniciar();
    }
}