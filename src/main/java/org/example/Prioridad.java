package org.example;

public enum Prioridad {
    EMERGENCIA(1), ATERRIZAJE(2), DESPEGUE(3);

    private int nivel;
    Prioridad(int nivel) { this.nivel = nivel; }
    public int getNivel() { return nivel; }
}
