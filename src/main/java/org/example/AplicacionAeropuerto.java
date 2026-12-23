package org.example;

import java.util.Scanner;

public class AplicacionAeropuerto {
    private Scanner entrada;
    private Aeropuerto aeropuerto;
    private int acontecimientosMostrados;

    public AplicacionAeropuerto() {
        entrada = new Scanner(System.in);
        aeropuerto = new Aeropuerto();
    }
    public void ejecutar() {
        System.out.println("SISTEMA DE GESTIÓN DE AEROPUERTO");
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Opción: ", 0, 14);
            switch (opcion) {
                case 1: registrarAeronave(); break;
                case 2: registrarVuelo(); break;
                case 3: registrarPasajero(); break;
                case 4: registrarRecurso(); break;
                case 5: gestionarPreparacion(); break;
                case 6:
                    System.out.println(aeropuerto.declararEmergencia(leerTexto("Código de llegada: ")));
                    break;
                case 7: cambiarDisponibilidad(); break;
                case 8:
                    System.out.println(aeropuerto.cancelarVuelo(leerTexto("Código de vuelo: ")));
                    break;
                case 9: mostrarVuelos(false); break;
                case 10: mostrarVuelos(true); break;
                case 11: mostrarRecursos(); break;
                case 12: avanzarTurnos(); break;
                case 13: mostrarEstadisticas(); break;
                case 14: cargarDemostracion(); break;
                case 0: System.out.println("Programa finalizado."); break;
            }
            mostrarAcontecimientos();
        } while (opcion != 0);
    }
    public void mostrarMenu() {
        System.out.println("\n--- Turno actual: " + aeropuerto.getTurnoActual() + " ---");
        System.out.println("1. Registrar aeronave");
        System.out.println("2. Registrar vuelo");
        System.out.println("3. Registrar pasajero en un vuelo de salida");
        System.out.println("4. Registrar puerta, pista o terminal de carga");
        System.out.println("5. Gestionar embarque o preparación de carga");
        System.out.println("6. Declarar aterrizaje de emergencia");
        System.out.println("7. Habilitar o deshabilitar recurso");
        System.out.println("8. Cancelar vuelo");
        System.out.println("9. Consultar vuelos registrados y pasajeros");
        System.out.println("10. Consultar vuelos en espera");
        System.out.println("11. Consultar puertas, terminales y pistas");
        System.out.println("12. Avanzar uno o varios turnos");
        System.out.println("13. Consultar estadísticas");
        System.out.println("14. Cargar escenario de demostración");
        System.out.println("0. Salir");
    }
    public void registrarAeronave() {
        System.out.println("1. Comercial | 2. Privada | 3. Carga");
        int tipo = leerEntero("Tipo: ", 1, 3);
        String rut = leerTexto("RUT de la aeronave: ");
        String modelo = leerTexto("Modelo: ");
        String unidad = "pasajeros";

        if (tipo == 3) { unidad = "kg"; }

        int capacidad = leerEntero("Capacidad en " + unidad + ": ", 1, 1000000);

        Aeronave aeronave;

        if (tipo == 1) {
            aeronave = new AeronaveComercial(rut, modelo, capacidad); }
        else if (tipo == 2) {
            aeronave = new AeronavePrivada(rut, modelo, capacidad); }
        else {
            aeronave = new AeronaveCarga(rut, modelo, capacidad); }
        System.out.println(aeropuerto.registrarAeronave(aeronave));
    }
    public void registrarVuelo() {
        if (aeropuerto.getAeronaves().length == 0) {
            System.out.println("Primero registra una aeronave.");
            return;
        }
        for (Aeronave aeronave : aeropuerto.getAeronaves()) {
            System.out.println(aeronave.obtenerInformacion());
        }
        String codigo = leerTexto("Código único de vuelo: ");
        String origen = leerTexto("Origen: ");
        String destino = leerTexto("Destino: ");
        String rut = leerTexto("RUT de la aeronave: ");
        int turno = leerEntero("Turno programado (0 a 1000000): ", 0, 1000000);
        int opcion = leerEntero("1. Llegada | 2. Salida: ", 1, 2);
        TipoOperacion tipo = TipoOperacion.LLEGADA;
        if (opcion == 2) { tipo = TipoOperacion.SALIDA; }
        System.out.println(aeropuerto.registrarVuelo(codigo, origen, destino, rut, turno, tipo));
    }
    public void registrarPasajero() {
        String vuelo = leerTexto("Vuelo de salida: ");
        String documento = leerTexto("Documento: ");
        String nombre = leerTexto("Nombre: ");
        System.out.println(aeropuerto.registrarPasajero(vuelo, documento, nombre));
    }
    public void registrarRecurso() {
        int tipo = leerEntero("1. Puerta | 2. Pista | 3. Terminal de carga: ", 1, 3);
        String codigo = leerTexto("Código único de recurso: ");
        if (tipo == 1) {
            int capacidad = leerEntero("Capacidad máxima de la aeronave (pasajeros): ", 1, 1000000);
            System.out.println(aeropuerto.registrarPuerta(new PuertaEmbarque(codigo, capacidad)));
        } else if (tipo == 2) {
            int longitud = leerEntero("1. Corta (solo privadas) | 2. Larga (todas): ", 1, 2);
            System.out.println(aeropuerto.registrarPista(new Pista(codigo, longitud == 2)));
        } else {
            int capacidad = leerEntero("Capacidad máxima de la aeronave (kg): ", 1, 1000000);
            System.out.println(aeropuerto.registrarTerminal(new TerminalCarga(codigo, capacidad)));
        }
    }
    public void gestionarPreparacion() {
        int tipo = leerEntero("1. Embarcar pasajero | 2. Confirmar carga preparada: ", 1, 2);
        String codigo = leerTexto("Código de vuelo: ");
        if (tipo == 1) {
            String documento = leerTexto("Documento del pasajero: ");
            System.out.println(aeropuerto.embarcarPasajero(codigo, documento));
        } else {
            System.out.println(aeropuerto.prepararCarga(codigo));
        }
    }
    private void cambiarDisponibilidad() {
        mostrarRecursos();
        String codigo = leerTexto("Código del recurso: ");
        int opcion = leerEntero("0. Deshabilitar | 1. Habilitar: ", 0, 1);
        System.out.println(aeropuerto.cambiarDisponibilidad(codigo, opcion == 1));
    }
    private void mostrarVuelos(boolean soloEspera) {
        int cantidad = 0;
        for (Vuelo vuelo : aeropuerto.getVuelos()) {
            boolean mostrar = !soloEspera;
            if (soloEspera) {
                mostrar = vuelo.estaPendiente(aeropuerto.getTurnoActual());
            }
            if (mostrar) {
                cantidad++;
                System.out.println(vuelo.obtenerInformacion(aeropuerto.getTurnoActual()));
                if (!soloEspera) {
                    for (String pasajero : vuelo.obtenerDetallePasajeros()) {
                        System.out.println("  " + pasajero);
                    }
                }
            }
        }
        if (cantidad == 0) { System.out.println("No hay vuelos para mostrar."); }
    }
    private void mostrarRecursos() {
        if (aeropuerto.getRecursosSalida().length == 0 && aeropuerto.getPistas().length == 0) {
            System.out.println("No hay recursos registrados.");
        }
        for (RecursoAeroportuario recurso : aeropuerto.getRecursosSalida()) {
            System.out.println(recurso.obtenerInformacion());
        }
        for (Pista pista : aeropuerto.getPistas()) {
            System.out.println(pista.obtenerInformacion() + " | Operaciones finalizadas: " + pista.getOperacionesRealizadas());
        }
    }
    private void avanzarTurnos() {
        int cantidad = leerEntero("Cantidad de turnos (1 a 1000): ", 1, 1000);
        for (int numero = 0; numero < cantidad; numero++) {
            aeropuerto.avanzarTurno();
            mostrarAcontecimientos();
        }
    }
    private void mostrarEstadisticas() {
        Estadisticas estadisticas = new Estadisticas();
        for (String linea : estadisticas.generarResumen(aeropuerto)) {
            System.out.println(linea);
        }
    }
    private void mostrarAcontecimientos() {
        String[] acontecimientos = aeropuerto.getAcontecimientos();
        while (acontecimientosMostrados < acontecimientos.length) {
            System.out.println(acontecimientos[acontecimientosMostrados]);
            acontecimientosMostrados++;
        }
    }
    private void cargarDemostracion() {
        System.out.println("La demostración reemplaza los datos actuales y vuelve al turno 0.");
        int confirmar = leerEntero("1. Cargar | 0. Volver: ", 0, 1);
        if (confirmar == 0) { return; }
        EscenarioDemostracion escenario = new EscenarioDemostracion();
        aeropuerto = escenario.crearAeropuerto();
        acontecimientosMostrados = 0;
        System.out.println("Escenario cargado: 6 vuelos, 3 pasajeros, 3 puertas, 1 terminal y 2 pistas.");
        System.out.println("Avanza un turno: LLE1 y LLE2 aterrizan; SAL1, SAL2 y CAR1 esperan preparación.");
        System.out.println("Embarca D1 y D2 en SAL1, D3 en SAL2 y prepara CAR1 desde la opción 5.");
        System.out.println("Puedes declarar EME1 como emergencia aunque esté programado para el turno 8.");
    }
    private String leerTexto(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = entrada.nextLine().trim();
            if (texto.isEmpty()) { System.out.println("El texto no puede estar vacío."); }
        } while (texto.isEmpty());
        return texto;
    }
    private int leerEntero(String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(mensaje);
            if (entrada.hasNextInt()) {
                int numero = entrada.nextInt();
                entrada.nextLine();
                if (numero >= minimo && numero <= maximo) { return numero; }
                System.out.println("Ingresa un número entre " + minimo + " y " + maximo + ".");
            } else {
                entrada.nextLine();
                System.out.println("Ingresa un número entero válido.");
            }
        }
    }
}
