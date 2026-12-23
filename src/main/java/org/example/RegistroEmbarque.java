package org.example;

// El embarque pertenece a un vuelo; la identidad del pasajero puede reutilizarse.
public class RegistroEmbarque {
    private Pasajero pasajero;
    private boolean embarcado;
    public RegistroEmbarque(Pasajero pasajero) { this.pasajero = pasajero; }
    public Pasajero getPasajero() { return pasajero; }
    public boolean estaEmbarcado() { return embarcado; }
    public boolean embarcar() {
        if (embarcado) { return false; }
        embarcado = true;
        return true;
    }
}
