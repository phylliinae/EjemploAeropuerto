package org.example;

public class SolicitudOperacion {
    private Vuelo vuelo;
    private int ordenRegistro;
    public SolicitudOperacion(Vuelo vuelo, int ordenRegistro) {
        this.vuelo = vuelo;
        this.ordenRegistro = ordenRegistro;
    }
    public Vuelo getVuelo() { return vuelo; }
    public int getOrdenRegistro() { return ordenRegistro; }

    public boolean tienePrioridadSobre(SolicitudOperacion otra) {
        int prioridad = vuelo.getPrioridad().getNivel();
        int otraPrioridad = otra.vuelo.getPrioridad().getNivel();
        if (prioridad != otraPrioridad) { return prioridad < otraPrioridad; }
        if (vuelo.getTurnoProgramado() != otra.vuelo.getTurnoProgramado()) {
            return vuelo.getTurnoProgramado() < otra.vuelo.getTurnoProgramado();
        }
        return ordenRegistro < otra.ordenRegistro;
    }
}
