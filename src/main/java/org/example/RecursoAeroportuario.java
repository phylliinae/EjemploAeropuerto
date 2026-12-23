package org.example;

public abstract class RecursoAeroportuario implements Compatible {
    private String codigo;
    private boolean habilitado;
    private Vuelo vueloAsignado;

    public RecursoAeroportuario(String codigo) {
        this.codigo = codigo;
        habilitado = true;
    }
    public String getCodigo() { return codigo; }
    public boolean estaHabilitado() { return habilitado; }
    public Vuelo getVueloAsignado() { return vueloAsignado; }
    public boolean estaDisponible() { return habilitado && vueloAsignado == null; }
    public abstract String getDescripcion();
    public abstract boolean esCompatible(Aeronave aeronave);

    public boolean asignar(Vuelo vuelo) {
        if (!estaDisponible() || !esCompatible(vuelo.getAeronave())) {
            return false;
        }
        vueloAsignado = vuelo;
        return true;
    }
    public void liberar() { vueloAsignado = null; }

    public boolean cambiarDisponibilidad(boolean habilitado) {
        // Un cambio de disponibilidad no interrumpe una operación en curso.
        if (!habilitado && vueloAsignado != null) {
            if (vueloAsignado.getEstado() == EstadoVuelo.EN_OPERACION) {
                return false;
            }
        }
        this.habilitado = habilitado;
        return true;
    }
    public String obtenerInformacion() {
        String ocupacion = "Libre";
        if (vueloAsignado != null) {
            ocupacion = "Vuelo " + vueloAsignado.getCodigo();
        }
        return codigo + " | " + getDescripcion() + " | Habilitado: " + habilitado + " | " + ocupacion;
    }
}
