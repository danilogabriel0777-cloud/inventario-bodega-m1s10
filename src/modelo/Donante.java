package modelo;

/*
 * Proyecto: Sistema de Control de Bodega - Centro Una Familia de Familias
 * Autor: Danilo Gabriel Ramos Estacio
 * Fecha: 02/12/2026
 * Descripción: Clase Donante con constructores sobrecargados (M1-S9) y
 * encapsulamiento estricto de identificación y aportes (M1-S10).
 */
public class Donante {

    private final String identificacion;
    private String nombre;
    private String tipoDonante;
    private int totalAportes;

    public Donante(String identificacion, String nombre, String tipoDonante) {
        if (identificacion == null || identificacion.trim().isEmpty()) {
            throw new IllegalArgumentException("La identificación del donante es obligatoria.");
        }
        this.identificacion = identificacion.trim();
        setNombre(nombre);
        this.tipoDonante = (tipoDonante == null || tipoDonante.trim().isEmpty()) ? "Particular" : tipoDonante.trim();
        this.totalAportes = 0;
    }

    public Donante(String identificacion, String nombre) {
        this(identificacion, nombre, "Particular");
    }

    public String getIdentificacion() { return identificacion; }
    public String getNombre() { return nombre; }
    public String getTipoDonante() { return tipoDonante; }
    public int getTotalAportes() { return totalAportes; }

    public final void setNombre(String nombre) {
        if (nombre == null || nombre.trim().length() < 3) {
            throw new IllegalArgumentException("El nombre del donante debe tener al menos 3 caracteres.");
        }
        this.nombre = nombre.trim();
    }

    public void registrarAporte() {
        this.totalAportes++;
    }

    @Override
    public String toString() {
        return String.format("Donante: %-22s | ID: %-13s | Tipo: %-10s | Aportes: %d",
                nombre, identificacion, tipoDonante, totalAportes);
    }
}