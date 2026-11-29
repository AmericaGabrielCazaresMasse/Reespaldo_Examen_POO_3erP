package com.example.examen_3erp_poo.Modelo;

/**
 * Clase Abstracta Vehiculo, es la clase padre de AutoMovil y Motocicleta
 * Contiene los atributos placas, marca, modelo y numCajon. Tiene su propio
 * constructor y metodos getters y setters, ademas del metodo abstracto calcularTarifa()
 *
 * @author Cazares Masse América Gabriel
 * @version 28.11.2026
 */
public abstract class Vehiculo {
    protected String placas;
    protected String marca;
    protected String modelo;
    protected int numCajon;

    public Vehiculo(String placas, String marca, String modelo,int numCajon){
        this.placas = placas;
        this.marca = marca;
        this.modelo = modelo;
        this.numCajon = numCajon;
    }
    // Método abstracto calcularTarifa, las clases hijas Automovil y Motocicleta lo implementarán
    public abstract double calcularTarifa();

    // Método abstracto getTipo, las clases hijas Automovil y Motocicleta lo implementarán
    // para obtener el tipo de vehiculo que son
    public abstract String getTipo();

    public String getPlacas() {
        return placas;
    }

    public void setPlacas(String placas) {
        this.placas = placas;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getNumCajon() {
        return numCajon;
    }

    public void setNumCajon(int numCajon) {
        this.numCajon = numCajon;
    }

    // Metodo para convertir los datos del vehiculo en una sola cadena separada por ";"
    public String toLineaArchivo() {
        return getTipo() + ";" + placas + ";" + marca + ";" + modelo + ";" + numCajon;
    }

    // Sobreescribe el método toString() para mostrar la información.
    @Override
    public String toString() {
        return getTipo() + " | Placas: " + placas + " | Marca: " + marca
                + " | Modelo: " + modelo + " | Cajón: " + numCajon
                + " | Tarifa: $" + String.format("%.2f", calcularTarifa());
    }
}
