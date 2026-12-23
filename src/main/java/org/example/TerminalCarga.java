package org.example;

public class TerminalCarga extends RecursoAeroportuario {
    private int capacidadMaxima;
    public TerminalCarga(String codigo, int capacidadMaxima) {
        super(codigo);
        this.capacidadMaxima = capacidadMaxima;
    }
    @Override public String getDescripcion() { return "Terminal (hasta " + capacidadMaxima + " kg)"; }
    @Override public boolean esCompatible(Aeronave aeronave) {
        return !aeronave.permitePasajeros() && aeronave.getCapacidadCarga() <= capacidadMaxima;
    }
}
