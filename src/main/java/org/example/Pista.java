package org.example;

public class Pista extends RecursoAeroportuario {
    private boolean larga;
    private int operacionesRealizadas;
    public Pista(String codigo, boolean larga) {
        super(codigo);
        this.larga = larga;
    }
    public boolean esLarga() { return larga; }
    public int getOperacionesRealizadas() { return operacionesRealizadas; }
    @Override public String getDescripcion() {
        if (larga) { return "Pista larga"; }
        return "Pista corta";
    }
    @Override public boolean esCompatible(Aeronave aeronave) {
        return larga || !aeronave.requierePistaLarga();
    }
    public void registrarOperacionFinalizada() { operacionesRealizadas++; }
}
