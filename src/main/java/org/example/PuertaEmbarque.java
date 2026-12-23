package org.example;

public class PuertaEmbarque extends RecursoAeroportuario {
    private int capacidadMaxima;
    public PuertaEmbarque(String codigo, int capacidadMaxima) {
        super(codigo);
        this.capacidadMaxima = capacidadMaxima;
    }
    @Override public String getDescripcion() { return "Puerta (hasta " + capacidadMaxima + " pasajeros)"; }
    @Override public boolean esCompatible(Aeronave aeronave) {
        return aeronave.permitePasajeros() && aeronave.getCapacidadPasajeros() <= capacidadMaxima;
    }
}
