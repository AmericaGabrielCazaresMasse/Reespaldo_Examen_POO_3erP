package com.example.examen_3erp_poo.Modelo;

import java.io.IOException;

/**
 * Esta interfaz define los métodos para guardar y cargar los datos del
 * estacionamiento en un archivo de texto.
 *
 */
public interface GestionArchivos {

    // Guarda los vehículos en el archivo indicado por la ruta
    void guardar(String ruta) throws IOException;

    // Carga los vehículos en el archivo indicado por la ruta
    void cargar(String ruta) throws IOException;
}