package org.example;

public class AeronavePrivada extends Aeronave {
    private int capacidadPasajeros;
    public AeronavePrivada(String rut, String modelo, int capacidadPasajeros) {
        super(rut, modelo);
        this.capacidadPasajeros = capacidadPasajeros;
    }
    @Override public String getTipo() { return "Privada"; }
    @Override public boolean permitePasajeros() { return true; }
    @Override public boolean requierePistaLarga() { return false; }
    @Override public int getCapacidadPasajeros() { return capacidadPasajeros; }
}
