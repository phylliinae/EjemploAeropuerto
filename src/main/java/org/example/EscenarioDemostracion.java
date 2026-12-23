package org.example;

public class EscenarioDemostracion {
    public Aeropuerto crearAeropuerto() {
        Aeropuerto aeropuerto = new Aeropuerto();
        aeropuerto.registrarPuerta(new PuertaEmbarque("G1", 180));
        aeropuerto.registrarPuerta(new PuertaEmbarque("G2", 180));
        aeropuerto.registrarPuerta(new PuertaEmbarque("G3", 8));
        aeropuerto.registrarTerminal(new TerminalCarga("T1", 20000));
        aeropuerto.registrarPista(new Pista("L1", true));
        aeropuerto.registrarPista(new Pista("S1", false));
        aeropuerto.registrarAeronave(new AeronaveComercial("AC1", "Comercial 180", 180));
        aeropuerto.registrarAeronave(new AeronaveComercial("AC2", "Comercial 120", 120));
        aeropuerto.registrarAeronave(new AeronavePrivada("AP1", "Privada 4", 4));
        aeropuerto.registrarAeronave(new AeronavePrivada("AP2", "Privada 6", 6));
        aeropuerto.registrarAeronave(new AeronaveCarga("AG1", "Carguero 10000", 10000));
        aeropuerto.registrarAeronave(new AeronaveComercial("AE1", "Comercial 150", 150));
        aeropuerto.registrarVuelo("SAL1", "Santiago", "Lima", "AC1", 1, TipoOperacion.SALIDA);
        aeropuerto.registrarVuelo("SAL2", "Santiago", "Temuco", "AP1", 1, TipoOperacion.SALIDA);
        aeropuerto.registrarVuelo("CAR1", "Santiago", "Iquique", "AG1", 1, TipoOperacion.SALIDA);
        aeropuerto.registrarVuelo("LLE1", "Lima", "Santiago", "AC2", 1, TipoOperacion.LLEGADA);
        aeropuerto.registrarVuelo("LLE2", "Temuco", "Santiago", "AP2", 1, TipoOperacion.LLEGADA);
        aeropuerto.registrarVuelo("EME1", "Buenos Aires", "Santiago", "AE1", 8, TipoOperacion.LLEGADA);
        aeropuerto.registrarPasajero("SAL1", "D1", "Ana Pérez");
        aeropuerto.registrarPasajero("SAL1", "D2", "Luis Soto");
        aeropuerto.registrarPasajero("SAL2", "D3", "Eva Díaz");
        return aeropuerto;
    }
}
