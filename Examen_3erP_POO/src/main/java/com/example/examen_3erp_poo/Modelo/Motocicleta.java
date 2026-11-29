package com.example.examen_3erp_poo.Modelo;

/**
 * Esta clase implementa a la motocicleta, una de las clases hijas de Vehiculo
 * Contiene un contructor que llama al constructor de su clase padre, y
 * la implemetacion de los métodos abstractos calcularTarifa y getTipo.
 *
 * @author Cazares Masse América Gabriel
 * @version 28.11.2026
 */
public class Motocicleta extends Vehiculo {
    public static final double TARIFA_MOTOCICLETA = 15.0;

    public Motocicleta(String placas, String marca, String modelo,int numCajon){
        super(placas, marca,modelo,numCajon);
    }

    // Método que devuelve la tarifa de un vehiculo tipo Motocicleta
    @Override
    public double calcularTarifa() {
        return TARIFA_MOTOCICLETA;
    }

    // Método que devuelve el tipo de un objeto de esta clase.
    @Override
    public String getTipo(){
        return "MOTOCICLETA ";
    }
}