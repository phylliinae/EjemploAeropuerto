package org.example;

// Generalización: aquí se reúnen los datos comunes de las tres aeronaves.
public abstract class Aeronave {
    private String rut;
    private String modelo;

    public Aeronave(String rut, String modelo) {
        this.rut = rut;
        this.modelo = modelo;
    }
    public String getRut() { return rut; }
    public String getModelo() { return modelo; }
    public abstract String getTipo();
    public abstract boolean permitePasajeros();
    public abstract boolean requierePistaLarga();
    public int getCapacidadPasajeros() { return 0; }
    public int getCapacidadCarga() { return 0; }

    public String obtenerInformacion() {
        return rut + " | " + getTipo() + " | " + modelo
            + " | Pasajeros: " + getCapacidadPasajeros() + " | Carga (kg): " + getCapacidadCarga();
    }
}
