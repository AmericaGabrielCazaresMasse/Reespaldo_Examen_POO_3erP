package com.example.examen_3erp_poo.Modelo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Esta clase representa el estacionamiento.
 * Guarda los vehículos en un HashMap usando las placas como clave,
 * y permite agregar, buscar, retirar y listar vehículos,
 * además de guardarlos y cargarlos desde un archivo de texto.
 *
 * @author Cazares Masse América Gabriel
 * @version 28.11.2026
 */
public class Estacionamiento implements GestionArchivos {

    public static final int TOTAL_CAJONES = 10;
    private HashMap<String, Vehiculo> vehiculos = new HashMap<String, Vehiculo>();
    private ArrayList<String> erroresCarga = new ArrayList<String>();
    private int cargados = 0;


    public ArrayList<String> getErroresCarga() {
        return erroresCarga;
    }

    public int getCargadosUltimaCarga() {
        return cargados;
    }

    public int getTotalVehiculos() {
        return vehiculos.size();
    }

    public boolean isCajonOcupado(int numCajon) {
        boolean ocupado = false;
        for (Vehiculo vehiculo : vehiculos.values()) {
            if (vehiculo.getNumCajon() == numCajon) {
                ocupado = true;
            }
        }
        return ocupado;
    }

    public void agregarVehiculo(Vehiculo vehiculo) throws DatoInvalidoException {
        String placasMayus = vehiculo.getPlacas().toUpperCase();
        int numCajon = vehiculo.getNumCajon();

        if (vehiculos.containsKey(placasMayus)) {
            throw new DatoInvalidoException("placas duplicadas: " + vehiculo.getPlacas());
        }
        if (numCajon < 1 || numCajon > TOTAL_CAJONES) {
            throw new DatoInvalidoException("cajón fuera de 1 a 10: " + numCajon);
        }
        if (isCajonOcupado(numCajon)) {
            throw new DatoInvalidoException("cajón ocupado: " + numCajon);
        }
        vehiculos.put(placasMayus, vehiculo);
    }

    public Vehiculo buscarPorPlacas(String placas) {
        if (placas == null) {
            return null;
        }
        String placasMayus = placas.trim().toUpperCase();
        return vehiculos.get(placasMayus);
    }

    public Vehiculo retirarPorPlacas(String placas) {
        if (placas == null) {
            return null;
        }
        String placasMayus = placas.trim().toUpperCase();
        return vehiculos.remove(placasMayus);
    }

    // Devuelve los vehículos ordenados por número de cajón, del 1 al 10
    public ArrayList<Vehiculo> getVehiculosPorCajon() {
        ArrayList<Vehiculo> ordenados = new ArrayList<Vehiculo>();
        for (int numCajon = 1; numCajon <= TOTAL_CAJONES; numCajon++) {
            for (Vehiculo vehiculo : vehiculos.values()) {
                if (vehiculo.getNumCajon() == numCajon) {
                    ordenados.add(vehiculo);
                }
            }
        }
        return ordenados;
    }

    // Devuelve todos los vehículos en texto, uno por línea
    public String listarVehiculos() {
        if (vehiculos.isEmpty()) {
            return "No hay vehículos estacionados.";
        }
        String textoLista = "";
        for (Vehiculo vehiculo : getVehiculosPorCajon()) {
            textoLista = textoLista + vehiculo.toString() + "\n";
        }
        return textoLista.trim();
    }

    // Guarda todos los vehículos en el archivo, uno por línea
    @Override
    public void guardar(String ruta) throws IOException {
        BufferedWriter escritor = new BufferedWriter(new FileWriter(ruta));
        for (Vehiculo vehiculo : getVehiculosPorCajon()) {
            escritor.write(vehiculo.toLineaArchivo());
            escritor.newLine();
        }
        escritor.close();
    }

    // Lee el archivo línea por línea y carga los vehículos válidos
    @Override
    public void cargar(String ruta) throws IOException {
        erroresCarga.clear();
        cargados = 0;
        BufferedReader lector = new BufferedReader(new FileReader(ruta));
        String linea;
        int numLinea = 0;
        while ((linea = lector.readLine()) != null) {
            numLinea++;
            if (linea.trim().isEmpty()) {
                continue;
            }
            try {
                Vehiculo vehiculo = crearVehiculo(linea);
                agregarVehiculo(vehiculo);
                cargados++;
            } catch (DatoInvalidoException error) {
                erroresCarga.add("Línea " + numLinea + ": " + error.getMessage() + " (registro omitido)");
            }
        }
        lector.close();
    }

    // Convierte una línea del archivo en un Automovil o una Motocicleta
    private Vehiculo crearVehiculo(String linea) throws DatoInvalidoException {
        String[] partes = linea.split(";", -1);
        if (partes.length != 5) {
            throw new DatoInvalidoException("número incorrecto de campos " +
                    "(se esperaban 5, se recibieron " + partes.length + ")");
        }
        String tipo = partes[0].trim();
        String placas = partes[1].trim();
        String marca = partes[2].trim();
        String modelo = partes[3].trim();
        String cajonTexto = partes[4].trim();
        if (tipo.isEmpty() || placas.isEmpty() || marca.isEmpty()
                || modelo.isEmpty() || cajonTexto.isEmpty()) {
            throw new DatoInvalidoException("campos vacíos");
        }
        int numCajon;
        try {
            numCajon = Integer.parseInt(cajonTexto);
        } catch (NumberFormatException error) {
            throw new DatoInvalidoException("cajón no numérico: " + cajonTexto);
        }
        if (numCajon < 1 || numCajon > TOTAL_CAJONES) {
            throw new DatoInvalidoException("cajón fuera de 1 a 10: " + numCajon);
        }
        String tipoMayus = tipo.toUpperCase();
        if (tipoMayus.equals("AUTOMOVIL") || tipoMayus.equals("AUTOMÓVIL")) {
            return new Automovil(placas.toUpperCase(), marca, modelo, numCajon);
        } else if (tipoMayus.equals("MOTOCICLETA")) {
            return new Motocicleta(placas.toUpperCase(), marca, modelo, numCajon);
        } else {
            throw new DatoInvalidoException("tipo desconocido: " + tipo);
        }
    }
}