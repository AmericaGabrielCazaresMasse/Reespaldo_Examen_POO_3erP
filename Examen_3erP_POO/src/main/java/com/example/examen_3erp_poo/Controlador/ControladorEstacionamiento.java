package com.example.examen_3erp_poo.Controlador;

import com.example.examen_3erp_poo.Modelo.Estacionamiento;
import com.example.examen_3erp_poo.Modelo.Vehiculo;
import com.example.examen_3erp_poo.Vista.VistaEstacionamiento;

import java.io.File;
import java.io.IOException;

/**
 * Esta clase es el controlador del estacionamiento. Comunica la vista con el modelo
 * y decide qué hacer cuando el usuario presiona un botón.
 *
 * @author Cazares Masse América Gabriel
 * @version 28.11.2026
 */
public class ControladorEstacionamiento {

    private Estacionamiento estacionamiento;
    private VistaEstacionamiento vista;

    public ControladorEstacionamiento(Estacionamiento estacionamiento, VistaEstacionamiento vista) {
        this.estacionamiento = estacionamiento;
        this.vista = vista;
    }

    // Asigna a cada botón lo que debe hacer y muestra la ventana
    public void iniciar() {
        vista.getBtnCargar().setOnAction(e -> cargarArchivo());
        vista.getBtnMostrar().setOnAction(e -> mostrarVehiculos());
        vista.getBtnBuscar().setOnAction(e -> buscarVehiculo());
        vista.getBtnRetirar().setOnAction(e -> retirarVehiculo());
        vista.getBtnGuardar().setOnAction(e -> guardarArchivo());
        vista.mostrar();
    }

    // Muestra todos los vehículos que hay estacionados
    private void mostrarVehiculos() {
        vista.mostrarMensaje(estacionamiento.listarVehiculos());
    }

    // Carga los vehículos desde el archivo que elija el usuario
    private void cargarArchivo() {
        File archivo = vista.pedirArchivoParaCargar();
        if (archivo == null) {
            return;
        }
        try {
            estacionamiento.cargar(archivo.getAbsolutePath());
            String mensaje = "";
            mensaje = mensaje + "Se cargaron " + estacionamiento.getCargadosUltimaCarga() +
                    " vehículo(s) de " + archivo.getName() + ".\n";
            mensaje = mensaje + "Total en el estacionamiento: " + estacionamiento.getTotalVehiculos() + ".\n";
            if (!estacionamiento.getErroresCarga().isEmpty()) {
                mensaje = mensaje + "\nErrores de validación (esos registros se omitieron):\n";
                for (String error : estacionamiento.getErroresCarga()) {
                    mensaje = mensaje + error + "\n";
                }
            }
            vista.mostrarMensaje(mensaje.trim());
        } catch (IOException e) {
            vista.mostrarMensaje("Error de lectura/escritura al cargar el archivo: " + e.getMessage());
        }
    }

    // Busca un vehículo por las placas que escribió el usuario
    private void buscarVehiculo() {
        String placas = vista.getPlacas();
        if (placas.isEmpty()) {
            vista.mostrarMensaje("Escribe las placas en el campo de arriba para buscar.");
            return;
        }
        Vehiculo vehiculo = estacionamiento.buscarPorPlacas(placas);
        if (vehiculo == null) {
            vista.mostrarMensaje("No se encontró ningún vehículo con placas " + placas.toUpperCase() + ".");
        } else {
            vista.mostrarMensaje("Vehículo encontrado:\n" + vehiculo.toString());
        }
    }

    // Retira un vehículo por las placas que escribió el usuario
    private void retirarVehiculo() {
        String placas = vista.getPlacas();
        if (placas.isEmpty()) {
            vista.mostrarMensaje("Escribe las placas en el campo de arriba para retirar.");
            return;
        }
        Vehiculo vehiculo = estacionamiento.retirarPorPlacas(placas);
        if (vehiculo == null) {
            vista.mostrarMensaje("No se encontró ningún vehículo con placas " +
                    placas.toUpperCase() + " para retirar.");
        } else {
            vista.mostrarMensaje("Vehículo retirado:\n" + vehiculo.toString()
                    + "\nCajón " + vehiculo.getNumCajon() + " libre. Total ahora: " +
                    estacionamiento.getTotalVehiculos() + ".");
        }
    }

    // Guarda los vehículos en el archivo que elija el usuario
    private void guardarArchivo() {
        File archivo = vista.pedirArchivoParaGuardar();
        if (archivo == null) {
            return;
        }
        try {
            estacionamiento.guardar(archivo.getAbsolutePath());
            Estacionamiento copia = new Estacionamiento();
            copia.cargar(archivo.getAbsolutePath());
            vista.mostrarMensaje("Se guardaron " + estacionamiento.getTotalVehiculos() + " vehículo(s) en "
                    + archivo.getName() + ".\nVerificación: una nueva instancia recuperó "
                    + copia.getTotalVehiculos() + " vehículo(s) de ese archivo.");
        } catch (IOException e) {
            vista.mostrarMensaje("Error de lectura/escritura al guardar el archivo: " + e.getMessage());
        }
    }
}
