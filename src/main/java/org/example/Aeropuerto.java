package org.example;

import java.util.Arrays;

public class Aeropuerto {
    private Aeronave[] aeronaves;
    private int cantidadAeronaves;
    private Vuelo[] vuelos;
    private int cantidadVuelos;
    private Pasajero[] pasajeros;
    private int cantidadPasajeros;
    private RecursoAeroportuario[] recursosSalida;
    private int cantidadRecursosSalida;
    private Pista[] pistas;
    private int cantidadPistas;
    private SolicitudOperacion[] solicitudes;
    private int cantidadSolicitudes;
    private String[] acontecimientos;
    private int cantidadAcontecimientos;
    private int turnoActual;
    private int siguienteSolicitud;

    public Aeropuerto() {
        aeronaves = new Aeronave[50];
        vuelos = new Vuelo[10];
        pasajeros = new Pasajero[10];
        recursosSalida = new RecursoAeroportuario[10];
        pistas = new Pista[10];
        solicitudes = new SolicitudOperacion[aeronaves.length];
        acontecimientos = new String[10];
        turnoActual = 0;
        siguienteSolicitud = 1;
    }
    public int getTurnoActual() { return turnoActual; }
    // Cada contador indica cuántas posiciones están ocupadas.
    // Las consultas devuelven únicamente esas posiciones, sin los espacios null.
    public Aeronave[] getAeronaves() { return Arrays.copyOf(aeronaves, cantidadAeronaves); }
    public Vuelo[] getVuelos() { return Arrays.copyOf(vuelos, cantidadVuelos); }
    public Pista[] getPistas() { return Arrays.copyOf(pistas, cantidadPistas); }
    public RecursoAeroportuario[] getRecursosSalida() { return Arrays.copyOf(recursosSalida, cantidadRecursosSalida); }
    public String[] getAcontecimientos() { return Arrays.copyOf(acontecimientos, cantidadAcontecimientos); }
    private void registrarAcontecimiento(String texto) {
        if (cantidadAcontecimientos == acontecimientos.length) {
            acontecimientos = Arrays.copyOf(acontecimientos, acontecimientos.length * 2);
        }
        acontecimientos[cantidadAcontecimientos] = "[Turno " + turnoActual + "] " + texto;
        cantidadAcontecimientos++;
    }

    public Aeronave buscarAeronave(String rut) {
        for (int i = 0; i < cantidadAeronaves; i++) {
            Aeronave aeronave = aeronaves[i];
            if (aeronave.getRut().equalsIgnoreCase(rut)) { return aeronave; }
        }
        return null;
    }
    public Vuelo buscarVuelo(String codigo) {
        for (int i = 0; i < cantidadVuelos; i++) {
            Vuelo vuelo = vuelos[i];
            if (vuelo.getCodigo().equalsIgnoreCase(codigo)) { return vuelo; }
        }
        return null;
    }
    public RecursoAeroportuario buscarRecurso(String codigo) {
        for (int i = 0; i < cantidadRecursosSalida; i++) {
            RecursoAeroportuario recurso = recursosSalida[i];
            if (recurso.getCodigo().equalsIgnoreCase(codigo)) { return recurso; }
        }
        for (int i = 0; i < cantidadPistas; i++) {
            Pista pista = pistas[i];
            if (pista.getCodigo().equalsIgnoreCase(codigo)) { return pista; }
        }
        return null;
    }
    public String registrarAeronave(Aeronave aeronave) {
        if (buscarAeronave(aeronave.getRut()) != null) { return "Ya existe ese RUT."; }
        if (aeronave.getCapacidadPasajeros() <= 0 && aeronave.getCapacidadCarga() <= 0) {
            return "La capacidad debe ser positiva.";
        }
        if (cantidadAeronaves == aeronaves.length) {
            return "No hay espacio para más aeronaves (máximo 50).";
        }
        aeronaves[cantidadAeronaves] = aeronave;
        cantidadAeronaves++;
        return "Aeronave registrada.";
    }
    public String registrarVuelo(String codigo, String origen, String destino, String rut,
                                 int turno, TipoOperacion tipo) {
        if (buscarVuelo(codigo) != null) { return "Ya existe ese código de vuelo."; }
        Aeronave aeronave = buscarAeronave(rut);
        if (aeronave == null) { return "Aeronave no encontrada."; }
        if (turno < 0) { return "El turno no puede ser negativo."; }
        if (origen.equalsIgnoreCase(destino)) { return "Origen y destino deben ser diferentes."; }
        for (int i = 0; i < cantidadVuelos; i++) {
            Vuelo vuelo = vuelos[i];
            if (vuelo.getAeronave() == aeronave && vuelo.estaActivo()) {
                return "La aeronave ya tiene un vuelo activo.";
            }
        }
        if (cantidadVuelos == vuelos.length) {
            vuelos = Arrays.copyOf(vuelos, vuelos.length * 2);
        }
        vuelos[cantidadVuelos] = new Vuelo(codigo, origen, destino, aeronave, turno, tipo);
        cantidadVuelos++;
        return "Vuelo registrado.";
    }
    public String registrarPuerta(PuertaEmbarque puerta) { return registrarRecursoSalida(puerta); }
    public String registrarTerminal(TerminalCarga terminal) { return registrarRecursoSalida(terminal); }
    private String registrarRecursoSalida(RecursoAeroportuario recurso) {
        if (buscarRecurso(recurso.getCodigo()) != null) { return "Ya existe ese código de recurso."; }
        if (cantidadRecursosSalida == recursosSalida.length) {
            recursosSalida = Arrays.copyOf(recursosSalida, recursosSalida.length * 2);
        }
        recursosSalida[cantidadRecursosSalida] = recurso;
        cantidadRecursosSalida++;
        return "Recurso registrado.";
    }
    public String registrarPista(Pista pista) {
        if (buscarRecurso(pista.getCodigo()) != null) { return "Ya existe ese código de recurso."; }
        if (cantidadPistas == pistas.length) {
            pistas = Arrays.copyOf(pistas, pistas.length * 2);
        }
        pistas[cantidadPistas] = pista;
        cantidadPistas++;
        return "Pista registrada.";
    }
    public String registrarPasajero(String codigoVuelo, String documento, String nombre) {
        Vuelo vuelo = buscarVuelo(codigoVuelo);
        if (vuelo == null) { return "Vuelo no encontrado."; }
        Pasajero pasajero = null;
        for (int i = 0; i < cantidadPasajeros; i++) {
            Pasajero existente = pasajeros[i];
            if (existente.getDocumento().equalsIgnoreCase(documento)) { pasajero = existente; }
        }
        if (pasajero != null && !pasajero.getNombre().equalsIgnoreCase(nombre)) {
            return "Ese documento ya está registrado con otro nombre.";
        }
        boolean nuevo = pasajero == null;
        if (nuevo) { pasajero = new Pasajero(documento, nombre); }
        if (!vuelo.registrarPasajero(pasajero)) {
            return "Registro rechazado: verifica salida de pasajeros, estado, cupo y documento duplicado.";
        }
        if (nuevo) {
            if (cantidadPasajeros == pasajeros.length) {
                pasajeros = Arrays.copyOf(pasajeros, pasajeros.length * 2);
            }
            pasajeros[cantidadPasajeros] = pasajero;
            cantidadPasajeros++;
        }
        // Si estaba listo para despegar, el nuevo pasajero debe embarcar primero.
        quitarSolicitud(vuelo);
        if (vuelo.getRecursoSalida() != null) { vuelo.actualizarEstado(EstadoVuelo.ESPERANDO_PREPARACION); }
        return "Pasajero registrado en " + codigoVuelo + ".";
    }
    public String embarcarPasajero(String codigoVuelo, String documento) {
        Vuelo vuelo = buscarVuelo(codigoVuelo);
        if (vuelo == null) { return "Vuelo no encontrado."; }
        if (!vuelo.embarcarPasajero(documento)) {
            return "No se pudo embarcar: verifica puerta asignada, pasajero registrado, estado y embarque previo.";
        }
        prepararVuelos();
        return "Pasajero embarcado.";
    }
    public String prepararCarga(String codigoVuelo) {
        Vuelo vuelo = buscarVuelo(codigoVuelo);
        if (vuelo == null) { return "Vuelo no encontrado."; }
        if (!vuelo.confirmarCarga()) { return "Solo se prepara carga de una salida de carga pendiente."; }
        prepararVuelos();
        return "Carga preparada.";
    }
    private void eliminarSolicitud(int indice) {
        // Desplazamos las solicitudes siguientes para cerrar el espacio libre.
        for (int i = indice; i < cantidadSolicitudes - 1; i++) {
            solicitudes[i] = solicitudes[i + 1];
        }
        cantidadSolicitudes--;
        solicitudes[cantidadSolicitudes] = null;
    }

    private void quitarSolicitud(Vuelo vuelo) {
        for (int indice = cantidadSolicitudes - 1; indice >= 0; indice--) {
            if (solicitudes[indice].getVuelo() == vuelo) { eliminarSolicitud(indice); }
        }
    }
    private void solicitarPista(Vuelo vuelo) {
        for (int i = 0; i < cantidadSolicitudes; i++) {
            SolicitudOperacion solicitud = solicitudes[i];
            if (solicitud.getVuelo() == vuelo) { return; }
        }
        // Hay como máximo una solicitud por aeronave activa.
        solicitudes[cantidadSolicitudes] = new SolicitudOperacion(vuelo, siguienteSolicitud);
        cantidadSolicitudes++;
        siguienteSolicitud++;
        registrarAcontecimiento("Solicitud de pista: " + vuelo.getCodigo() + " (" + vuelo.getPrioridad() + ").");
    }
    private void asignarRecursoSalida(Vuelo vuelo) {
        for (int i = 0; i < cantidadRecursosSalida; i++) {
            RecursoAeroportuario recurso = recursosSalida[i];
            // Polimorfismo: puerta y terminal aplican sus propias compatibilidades.
            if (recurso.asignar(vuelo)) {
                vuelo.asignarRecursoSalida(recurso);
                registrarAcontecimiento("Recurso " + recurso.getCodigo() + " asignado a " + vuelo.getCodigo() + ".");
                return;
            }
        }
    }
    private void prepararVuelos() {
        for (int i = 0; i < cantidadVuelos; i++) {
            Vuelo vuelo = vuelos[i];
            if (vuelo.estaPendiente(turnoActual)) {
                if (vuelo.getTipoOperacion() == TipoOperacion.SALIDA && vuelo.getRecursoSalida() == null) {
                    asignarRecursoSalida(vuelo);
                }
                if (vuelo.getTipoOperacion() == TipoOperacion.SALIDA && vuelo.getRecursoSalida() == null) {
                    vuelo.actualizarEstado(EstadoVuelo.ESPERANDO_RECURSO);
                    quitarSolicitud(vuelo);
                } else if (!vuelo.estaPreparado()) {
                    vuelo.actualizarEstado(EstadoVuelo.ESPERANDO_PREPARACION);
                    quitarSolicitud(vuelo);
                } else {
                    vuelo.actualizarEstado(EstadoVuelo.ESPERANDO_PISTA);
                    solicitarPista(vuelo);
                }
            }
        }
    }
    private void ordenarSolicitudes() {
        // Ordenación por selección: prioridad, turno programado y orden de solicitud.
        for (int inicio = 0; inicio < cantidadSolicitudes; inicio++) {
            int mejor = inicio;
            for (int indice = inicio + 1; indice < cantidadSolicitudes; indice++) {
                if (solicitudes[indice].tienePrioridadSobre(solicitudes[mejor])) { mejor = indice; }
            }
            SolicitudOperacion temporal = solicitudes[inicio];
            solicitudes[inicio] = solicitudes[mejor];
            solicitudes[mejor] = temporal;
        }
    }
    private Pista elegirPista(Aeronave aeronave) {
        // Preferir una corta para privados conserva las largas para los demás.
        for (int i = 0; i < cantidadPistas; i++) {
            Pista pista = pistas[i];
            if (!pista.esLarga() && pista.estaDisponible() && pista.esCompatible(aeronave)) { return pista; }
        }
        for (int i = 0; i < cantidadPistas; i++) {
            Pista pista = pistas[i];
            if (pista.estaDisponible() && pista.esCompatible(aeronave)) { return pista; }
        }
        return null;
    }
    private void asignarPistas() {
        ordenarSolicitudes();
        int indice = 0;
        while (indice < cantidadSolicitudes) {
            Vuelo vuelo = solicitudes[indice].getVuelo();
            Pista pista = elegirPista(vuelo.getAeronave());
            if (pista != null) {
                pista.asignar(vuelo);
                vuelo.iniciarOperacion(turnoActual);
                eliminarSolicitud(indice);
                registrarAcontecimiento("INICIA " + vuelo.getCodigo() + " en " + pista.getCodigo()
                    + " | " + vuelo.getPrioridad() + " | Retraso: " + vuelo.calcularRetraso(turnoActual));
            } else {
                // No bloquear la cola: otra solicitud puede usar una pista corta libre.
                indice++;
            }
        }
    }
    private void liberarRecursoSalida(Vuelo vuelo) {
        RecursoAeroportuario recurso = vuelo.getRecursoSalida();
        if (recurso != null) {
            recurso.liberar();
            vuelo.asignarRecursoSalida(null);
        }
    }
    public void avanzarTurno() {
        turnoActual++;
        registrarAcontecimiento("Comienza el turno.");
        for (int i = 0; i < cantidadPistas; i++) {
            Pista pista = pistas[i];
            Vuelo vuelo = pista.getVueloAsignado();
            if (vuelo != null && vuelo.getTurnoInicio() < turnoActual) {
                vuelo.actualizarEstado(EstadoVuelo.FINALIZADO);
                pista.registrarOperacionFinalizada();
                pista.liberar();
                liberarRecursoSalida(vuelo);
                registrarAcontecimiento("FINALIZA " + vuelo.getCodigo() + "; pista " + pista.getCodigo() + " liberada.");
            }
        }
        prepararVuelos();
        asignarPistas();
        for (int i = 0; i < cantidadVuelos; i++) {
            Vuelo vuelo = vuelos[i];
            if (vuelo.estaActivo() && vuelo.getEstado() != EstadoVuelo.EN_OPERACION) {
                if (vuelo.estaPendiente(turnoActual)) {
                    registrarAcontecimiento("Espera " + vuelo.getCodigo() + ": " + vuelo.getEstado()
                        + " | Retraso acumulado: " + vuelo.calcularRetraso(turnoActual));
                }
            }
        }
    }
    public String declararEmergencia(String codigo) {
        Vuelo vuelo = buscarVuelo(codigo);
        if (vuelo == null) { return "Vuelo no encontrado."; }
        if (!vuelo.declararEmergencia()) { return "Solo se declara emergencia en una llegada pendiente."; }
        registrarAcontecimiento("EMERGENCIA declarada para " + codigo + ".");
        prepararVuelos();
        // Atención inmediata en el turno actual, solo si existe una pista libre.
        asignarPistas();
        return "Emergencia registrada; ninguna operación en curso fue interrumpida.";
    }
    public String cancelarVuelo(String codigo) {
        Vuelo vuelo = buscarVuelo(codigo);
        if (vuelo == null) { return "Vuelo no encontrado."; }
        if (!vuelo.sePuedeModificar()) { return "No se puede cancelar un vuelo en operación, finalizado o ya cancelado."; }
        quitarSolicitud(vuelo);
        liberarRecursoSalida(vuelo);
        vuelo.actualizarEstado(EstadoVuelo.CANCELADO);
        registrarAcontecimiento("CANCELADO " + codigo + ".");
        prepararVuelos();
        return "Vuelo cancelado y recursos liberados.";
    }
    public String cambiarDisponibilidad(String codigo, boolean habilitado) {
        RecursoAeroportuario recurso = buscarRecurso(codigo);
        if (recurso == null) { return "Recurso no encontrado."; }
        if (!recurso.cambiarDisponibilidad(habilitado)) {
            return "No se puede deshabilitar un recurso con una operación en curso.";
        }
        Vuelo afectado = recurso.getVueloAsignado();
        if (!habilitado && afectado != null) {
            quitarSolicitud(afectado);
            liberarRecursoSalida(afectado);
            registrarAcontecimiento("El vuelo " + afectado.getCodigo() + " necesita reasignación.");
        }
        registrarAcontecimiento("Recurso " + codigo + " habilitado: " + habilitado + ".");
        prepararVuelos();
        return "Disponibilidad actualizada.";
    }
}
