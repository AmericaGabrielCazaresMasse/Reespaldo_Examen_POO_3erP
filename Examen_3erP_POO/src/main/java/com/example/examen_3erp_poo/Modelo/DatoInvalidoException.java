package com.example.examen_3erp_poo.Modelo;

/**
 * Esta clase define una excepción personalizada para los datos inválidos del estacionamiento.
 * Hereda de Exception y se utiliza cuando un dato no cumple con las reglas.
 *
 */
public class DatoInvalidoException extends Exception {

    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }
}

