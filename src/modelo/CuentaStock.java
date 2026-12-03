package modelo;

/*
 * Proyecto: Sistema de Control de Bodega - Centro Una Familia de Familias
 * Autor: Danilo Gabriel Ramos Estacio
 * Fecha: 02/12/2026
 * Descripción: Clase CuentaStock que protege la invariante de inventario (saldo >= 0)
 * lanzando excepciones ante ingresos no positivos o retiros superiores al saldo.
 */
public class CuentaStock {

    private final String codigoProducto;
    private int saldo;

    public CuentaStock(String codigoProducto, int saldoInicial) {
        if (codigoProducto == null || codigoProducto.trim().isEmpty()) {
            throw new IllegalArgumentException("Código de producto inválido.");
        }
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo.");
        }
        this.codigoProducto = codigoProducto.trim().toUpperCase();
        this.saldo = saldoInicial;
    }

    public String getCodigoProducto() { return codigoProducto; }
    public int getSaldo() { return saldo; }

    /**
     * Incrementa el saldo validando estrictamente monto > 0.
     */
    public void depositar(int monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("Violación de invariante: el monto a ingresar debe ser mayor a 0.");
        }
        this.saldo += monto;
    }

    /**
     * Descuenta unidades validando monto > 0 y monto <= saldo disponible.
     */
    public void retirar(int monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("Violación de invariante: el monto a despachar debe ser positivo.");
        }
        if (monto > this.saldo) {
            throw new IllegalStateException("Violación de invariante: stock insuficiente (" + this.saldo + " disponibles, se pidió " + monto + ").");
        }
        this.saldo -= monto;
    }

    @Override
    public String toString() {
        return "CuentaStock[" + codigoProducto + " | Saldo protegido: " + saldo + " uds]";
    }
}