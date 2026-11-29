package com.example.examen_3erp_poo.Modelo;

/**
 * Esta clase implementa al Automovil, una de las clases hijas de Vehiculo
 * Contiene un contrucstor que llama al constructor de su clase padre, y
 * la implementacion de los métodos abstractos calcularTarifa y getTipo.
 *
 * @author Cazares Masse América Gabriel
 * @version 28.11.2026
 */
public class Automovil extends Vehiculo {
    public static final double TARIFA_AUTOMOVIL = 30.0;

    public Automovil(String placas, String marca, String modelo,int numCajon){
        super(placas, marca,modelo,numCajon);
    }

    // Método que devuelve la tarifa de un vehiculo tipo Automovil
    @Override
    public double calcularTarifa() {
        return TARIFA_AUTOMOVIL;
    }

    // Método que devuelve el tipo de un objeto de esta clase.
    @Override
    public String getTipo(){
        return "AUTOMOVIL ";
    }
}
