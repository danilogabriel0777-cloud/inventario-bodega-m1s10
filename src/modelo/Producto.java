package modelo;

import java.time.LocalDate;

/*
 * Proyecto: Sistema de Control de Bodega - Centro Una Familia de Familias
 * Autor: Danilo Gabriel Ramos Estacio
 * Carrera: Ingeniería en Tecnologías de la Información (3er Semestre)
 * Fecha: 02/12/2026
 * Descripción: Clase del dominio Producto (M1-S9) con encapsulación estricta,
 * constructores sobrecargados con delegación this(...) y contador static.
 */
public class Producto {

    private static final int MIN_NOMBRE = 3;
    private static int totalProductosCreados = 0;

    private final String codigo;
    private String nombre;
    private String categoria;
    private int cantidad;
    private int stockMinimo;
    private final LocalDate fechaCaducidad;

    /**
     * Constructor principal completo con validación de invariantes.
     */
    public Producto(String codigo, String nombre, String categoria, int cantidadInicial, int stockMinimo, LocalDate fechaCaducidad) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código es obligatorio.");
        }
        if (cantidadInicial < 0) {
            throw new IllegalArgumentException("La cantidad inicial no puede ser negativa.");
        }
        this.codigo = codigo.trim().toUpperCase();
        setNombre(nombre);
        this.categoria = (categoria == null || categoria.trim().isEmpty()) ? "General" : categoria.trim();
        this.cantidad = cantidadInicial;
        this.stockMinimo = Math.max(1, stockMinimo);
        this.fechaCaducidad = fechaCaducidad;
        totalProductosCreados++;
    }

    /**
     * Constructor sobrecargado para artículos no perecibles (delega con this).
     */
    public Producto(String codigo, String nombre, String categoria, int cantidadInicial) {
        this(codigo, nombre, categoria, cantidadInicial, 2, null);
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public int getCantidad() { return cantidad; }
    public int getStockMinimo() { return stockMinimo; }
    public LocalDate getFechaCaducidad() { return fechaCaducidad; }
    public static int getTotalProductosCreados() { return totalProductosCreados; }

    /**
     * Setter validado: exige mínimo 3 caracteres (NO existe setCantidad).
     */
    public final void setNombre(String nombre) {
        if (nombre == null || nombre.trim().length() < MIN_NOMBRE) {
            throw new IllegalArgumentException("El nombre debe tener al menos " + MIN_NOMBRE + " caracteres.");
        }
        this.nombre = nombre.trim();
    }

    public boolean ingresar(int monto) {
        if (monto <= 0) return false;
        this.cantidad += monto;
        return true;
    }

    public boolean despachar(int monto) {
        if (monto <= 0 || monto > this.cantidad || estaCaducado()) {
            return false;
        }
        this.cantidad -= monto;
        return true;
    }

    public boolean estaCaducado() {
        return this.fechaCaducidad != null && LocalDate.now().isAfter(this.fechaCaducidad);
    }

    @Override
    public String toString() {
        String cad = (fechaCaducidad == null) ? "No perecible" : fechaCaducidad.toString();
        String estado = estaCaducado() ? "CADUCADO" : (cantidad <= stockMinimo ? "STOCK BAJO" : "Normal");
        return String.format("[%s] %-22s | Cat: %-13s | Stock: %2d | Cad: %-12s | Estado: %s",
                codigo, nombre, categoria, cantidad, cad, estado);
    }
}