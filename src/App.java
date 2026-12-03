import modelo.Beneficiario;
import modelo.CuentaStock;
import modelo.Donante;
import modelo.Producto;
import servicio.Bodega;
import java.time.LocalDate;

/*
 * Proyecto: Sistema de Control de Bodega - Centro Una Familia de Familias
 * Autor: Danilo Gabriel Ramos Estacio
 * Carrera: Ingeniería en Tecnologías de la Información (3er Semestre)
 * Fecha: 02/12/2026
 * Descripción: Clase principal App en el paquete raíz que integra Parte 1 (M1-S9)
 * y Parte 2 (M1-S10): bodega capacidad 10, 5 productos, 3 despachos, == vs alias,
 * CuentaStock con try-catch, Beneficiario enmascarado, Movimiento inmutable y copia defensiva.
 *
 * DECLARACIÓN DE IA
 * Herramienta de IA Generativa utilizada: Google Gemini
1. Prompt: "Explícame cómo implementar delegación de constructores con this(...) en Java,
* cómo prevenir fugas de representación mediante copias defensivas con Arrays.copyOf y cómo restringir métodos
* a nivel de paquete entre modelo y servicio".
2. Qué solucionó?: Me permitió estructurar la arquitectura en tres paquetes (modelo, servicio y paquete raíz),
* diseñar la clase inmutable Movimiento con atributos private final y validar las invariantes de inventario en
*  CuentaStock mediante excepciones controladas.
3. ¿Qué aprendí de ello?: Aprendí la diferencia práctica entre exponer una referencia directa frente a devolver
* una copia defensiva (Arrays.copyOf), cómo los modificadores private y de paquete (default) protegen el estado
* interno de los objetos frente a accesos no autorizados, y la importancia de validar cada fragmento mediante
* pruebas de ejecución y errores de compilación controlados en IntelliJ IDEA.
* NOTA IMPORTANTE DE AUTORÍA: Todo el diseño de las clases del dominio (Producto, Donante, CuentaStock, Movimiento,
* Beneficiario y Bodega), la lógica de negocio, las pruebas de ejecución en App y la verificación en el entorno de
* desarrollo fueron realizados y comprobados íntegramente por mí, tomando como base los ejercicios elaborados en
* clase y el material académico compartido por el docente.
 */
public class App {

    public static void main(String[] args) {
        System.out.println("=== PRÁCTICO-EXPERIMENTAL INTEGRADOR (M1-S9 + M1-S10) ===\n");

        // --- PARTE 1 (M1-S9): Bodega capacidad 10, 5 productos y 3 despachos ---
        Bodega bodega = new Bodega("Bodega Central - Centro Una Familia de Familias", 10);
        Donante don1 = new Donante("1790012345001", "Ferretería Quito S.A.", "Empresa");
        Donante don2 = new Donante("1723456789", "Carlos Mendoza"); // Constructor sobrecargado

        Producto p1 = new Producto("HER-01", "Martillo de uña", "Herramientas", 12);
        Producto p2 = new Producto("MAQ-01", "Taladro de pedestal", "Maquinaria", 3, 2, null);
        Producto p3 = new Producto("MAT-01", "Tablero MDF 15mm", "Materiales", 8);
        Producto p4 = new Producto("ALI-01", "Kit víveres básicos", "Alimentos", 10, 3, LocalDate.now().plusMonths(4));
        Producto p5 = new Producto("ALI-02", "Leche en polvo 1kg", "Alimentos", 5, 2, LocalDate.now().minusDays(5));

        System.out.println("[CP-01 Normal] Registrando 5 productos en bodega de capacidad 10...");
        bodega.agregarProducto(p1, don1);
        bodega.agregarProducto(p2, don1);
        bodega.agregarProducto(p3, don2);
        bodega.agregarProducto(p4, don2);
        bodega.agregarProducto(p5, don2);
        bodega.listarInventario();

        System.out.println("\n[CP-02 y CP-03] Ejecutando 3 despachos (2 válidos y 1 inválido)...");
        System.out.println("1. Despacho HER-01 (4 uds - Normal): " + (bodega.realizarDespacho("HER-01", 4) ? "APROBADO" : "RECHAZADO"));
        System.out.println("2. Despacho ALI-01 (10 uds - Límite stock 0): " + (bodega.realizarDespacho("ALI-01", 10) ? "APROBADO" : "RECHAZADO"));
        System.out.println("3. Despacho MAQ-01 (15 uds - Erróneo > stock): " + (bodega.realizarDespacho("MAQ-01", 15) ? "APROBADO" : "RECHAZADO (Stock insuficiente)"));

        // Demostración de == vs Alias y contador static (M1-S9 Puntos 6 y 7)
        System.out.println("\n[CP-04] Demostración de == vs Alias y contador static...");
        Producto aliasMartillo = p1;
        Producto otroMartillo = new Producto("HER-01", "Martillo de uña", "Herramientas", 8);
        System.out.println("p1 == aliasMartillo (misma referencia): " + (p1 == aliasMartillo));
        System.out.println("p1 == otroMartillo  (distinta instancia): " + (p1 == otroMartillo));
        System.out.println("Total de objetos Producto creados (static): " + Producto.getTotalProductosCreados());

        // --- PARTE 2 (M1-S10): Encapsulación estricta, CuentaStock, Beneficiario y Copia Defensiva ---
        System.out.println("\n[CP-05 Erróneo] Pruebas de invariante en CuentaStock con try-catch...");
        CuentaStock cuentaHer = new CuentaStock("HER-01", 8);
        try {
            cuentaHer.depositar(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada al ingresar negativo: " + e.getMessage());
        }
        try {
            cuentaHer.retirar(20);
        } catch (IllegalStateException e) {
            System.out.println("Excepción capturada al retirar más del saldo: " + e.getMessage());
        }

        System.out.println("\n[CP-06 Protección de datos] Beneficiario con cédula enmascarada...");
        Beneficiario fam1 = new Beneficiario("1724589632", "Familia Pillajo", 5);
        System.out.println(fam1.toString());

        // --- PUNTO 6 (M1-S10): Prueba de errores de compilación entre paquetes ---
        // Las siguientes 2 líneas generan error de compilación intencional si se descomenta:
        //System.out.println(fam1.cedula);          // ERROR: 'cedula' has private access in 'modelo.Beneficiario'
        //fam1.actualizarIntegrantes(6);            // ERROR: 'actualizarIntegrantes(int)' is not public in 'modelo.Beneficiario'. Cannot be accessed from outside package

        System.out.println("\n[CP-07 Encapsulación] Prueba de copia defensiva en Bodega...");
        Producto[] copiaSegura = bodega.getProductosCopiaDefensiva();
        copiaSegura[0] = null; // Alterar el arreglo devuelto NO afecta al arreglo interno de Bodega
        System.out.println("¿HER-01 sigue intacto dentro de Bodega tras anular copiaSegura[0]? "
                + (bodega.buscarPorCodigo("HER-01") != null));

        bodega.listarInventario();
        bodega.listarMovimientos();
    }
}