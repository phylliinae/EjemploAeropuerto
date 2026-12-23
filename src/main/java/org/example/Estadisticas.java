package org.example;

public class Estadisticas {
    // Dependencia: consulta un aeropuerto recibido, sin guardarlo como atributo.
    public String[] generarResumen(Aeropuerto aeropuerto) {
        int finalizados = 0;
        int cancelados = 0;
        int retrasados = 0;
        int emergencias = 0;
        int transportados = 0;
        long sumaRetrasos = 0;
        for (Vuelo vuelo : aeropuerto.getVuelos()) {
            if (vuelo.estaActivo() && vuelo.calcularRetraso(aeropuerto.getTurnoActual()) > 0) { retrasados++; }
            if (vuelo.getEstado() == EstadoVuelo.CANCELADO) { cancelados++; }
            if (vuelo.getEstado() == EstadoVuelo.FINALIZADO) {
                finalizados++;
                sumaRetrasos += vuelo.calcularRetraso(aeropuerto.getTurnoActual());
                if (vuelo.getPrioridad() == Prioridad.EMERGENCIA) { emergencias++; }
                if (vuelo.getTipoOperacion() == TipoOperacion.SALIDA) { transportados += vuelo.getCantidadPasajeros(); }
            }
        }
        double promedio = 0;
        if (finalizados > 0) { promedio = (double) sumaRetrasos / finalizados; }
        Pista[] pistas = aeropuerto.getPistas();
        String[] resumen = new String[8 + pistas.length];
        resumen[0] = "Turno actual: " + aeropuerto.getTurnoActual();
        resumen[1] = "Vuelos registrados: " + aeropuerto.getVuelos().length;
        resumen[2] = "Vuelos finalizados: " + finalizados;
        resumen[3] = "Vuelos cancelados: " + cancelados;
        resumen[4] = "Vuelos actualmente retrasados: " + retrasados;
        resumen[5] = "Aterrizajes de emergencia atendidos: " + emergencias;
        resumen[6] = "Retraso promedio de finalizados: " + String.format("%.2f", promedio) + " turnos";
        resumen[7] = "Pasajeros transportados en salidas: " + transportados;
        for (int i = 0; i < pistas.length; i++) {
            Pista pista = pistas[i];
            resumen[8 + i] = "Operaciones finalizadas en " + pista.getCodigo() + ": " + pista.getOperacionesRealizadas();
        }
        return resumen;
    }
}
