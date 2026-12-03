package modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/*
 * Proyecto: Sistema de Control de Bodega - Centro Una Familia de Familias
 * Autor: Danilo Gabriel Ramos Estacio
 * Fecha: 02/12/2026
 * Descripción: Clase inmutable (final y atributos private final sin setters)
 * para auditar cada ingreso o despacho realizado en la bodega.
 */
public final class Movimiento {

    private final String tipo; // "INGRESO" o "DESPACHO"
    private final String codigoProducto;
    private final int cantidad;
    private final LocalDateTime fechaHora;

    public Movimiento(String tipo, String codigoProducto, int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad del movimiento debe ser positiva.");
        }
        this.tipo = tipo;
        this.codigoProducto = codigoProducto;
        this.cantidad = cantidad;
        this.fechaHora = LocalDateTime.now();
    }

    public String getTipo() { return tipo; }
    public String getCodigoProducto() { return codigoProducto; }
    public int getCantidad() { return cantidad; }
    public LocalDateTime getFechaHora() { return fechaHora; }

    @Override
    public String toString() {
        String ts = fechaHora.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        return String.format("[%s] %-8s | Prod: %-8s | Cant: %2d", ts, tipo, codigoProducto, cantidad);
    }
}