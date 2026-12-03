package servicio;

import modelo.Donante;
import modelo.Movimiento;
import modelo.Producto;
import java.util.Arrays;

/*
 * Proyecto: Sistema de Control de Bodega - Centro Una Familia de Familias
 * Autor: Danilo Gabriel Ramos Estacio
 * Fecha: 02/12/2026
 * Descripción: Servicio Bodega que encapsula el arreglo interno de productos con
 * copia defensiva y registra un objeto inmutable Movimiento en cada operación.
 */
public class Bodega {

    private final String nombreBodega;
    private final Producto[] productos;
    private int cantidadRegistrada;
    private final Movimiento[] historialMovimientos;
    private int totalMovimientos;

    public Bodega(String nombreBodega, int capacidadMaxima) {
        if (capacidadMaxima <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor a 0.");
        }
        this.nombreBodega = nombreBodega;
        this.productos = new Producto[capacidadMaxima];
        this.cantidadRegistrada = 0;
        this.historialMovimientos = new Movimiento[100];
        this.totalMovimientos = 0;
    }

    public String getNombreBodega() { return nombreBodega; }
    public int getCapacidadMaxima() { return productos.length; }
    public int getCantidadRegistrada() { return cantidadRegistrada; }

    /**
     * Devuelve una COPIA DEFENSIVA del arreglo ocupado para evitar fuga de representación.
     */
    public Producto[] getProductosCopiaDefensiva() {
        return Arrays.copyOf(productos, cantidadRegistrada);
    }

    /**
     * Agrega un producto a la bodega y registra un Movimiento de INGRESO inmutable.
     */
    public boolean agregarProducto(Producto producto, Donante donante) {
        if (producto == null || cantidadRegistrada >= productos.length) {
            return false;
        }
        if (buscarPorCodigo(producto.getCodigo()) != null) {
            return false;
        }
        productos[cantidadRegistrada] = producto;
        cantidadRegistrada++;
        registrarMovimiento("INGRESO", producto.getCodigo(), producto.getCantidad());
        if (donante != null) {
            donante.registrarAporte();
        }
        return true;
    }

    public Producto buscarPorCodigo(String codigo) {
        if (codigo == null) return null;
        for (int i = 0; i < cantidadRegistrada; i++) {
            if (productos[i].getCodigo().equalsIgnoreCase(codigo.trim())) {
                return productos[i];
            }
        }
        return null;
    }

    /**
     * Ejecuta un despacho y, si es válido, registra un Movimiento de DESPACHO inmutable.
     */
    public boolean realizarDespacho(String codigo, int monto) {
        Producto encontrado = buscarPorCodigo(codigo);
        if (encontrado == null) {
            return false;
        }
        boolean exito = encontrado.despachar(monto);
        if (exito) {
            registrarMovimiento("DESPACHO", encontrado.getCodigo(), monto);
        }
        return exito;
    }

    private void registrarMovimiento(String tipo, String codigo, int cantidad) {
        if (totalMovimientos < historialMovimientos.length) {
            historialMovimientos[totalMovimientos] = new Movimiento(tipo, codigo, cantidad);
            totalMovimientos++;
        }
    }

    public void listarInventario() {
        System.out.println("\n============================================================================================");
        System.out.println("INVENTARIO: " + nombreBodega + " (" + cantidadRegistrada + "/" + productos.length + " espacios)");
        System.out.println("============================================================================================");
        for (int i = 0; i < cantidadRegistrada; i++) {
            System.out.println((i + 1) + ". " + productos[i].toString());
        }
        System.out.println("============================================================================================");
    }

    public void listarMovimientos() {
        System.out.println("\n--- HISTORIAL DE MOVIMIENTOS INMUTABLES (" + totalMovimientos + " registros) ---");
        for (int i = 0; i < totalMovimientos; i++) {
            System.out.println("  " + historialMovimientos[i].toString());
        }
    }
}