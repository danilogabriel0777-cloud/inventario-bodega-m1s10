package modelo;

/*
 * Proyecto: Sistema de Control de Bodega - Centro Una Familia de Familias
 * Autor: Danilo Gabriel Ramos Estacio
 * Fecha: 02/12/2026
 * Descripción: Clase Beneficiario que protege datos sensibles enmascarando
 * la cédula y restringiendo actualizarIntegrantes() al nivel de paquete (default).
 */
public class Beneficiario {

    private final String cedula;
    private String nombreFamilia;
    private int numeroIntegrantes;

    public Beneficiario(String cedula, String nombreFamilia, int numeroIntegrantes) {
        if (cedula == null || cedula.trim().length() < 6) {
            throw new IllegalArgumentException("Cédula inválida.");
        }
        if (numeroIntegrantes <= 0) {
            throw new IllegalArgumentException("El núcleo familiar debe tener al menos 1 integrante.");
        }
        this.cedula = cedula.trim();
        this.nombreFamilia = nombreFamilia.trim();
        this.numeroIntegrantes = numeroIntegrantes;
    }

    /**
     * Devuelve la cédula enmascarada (protección de datos personales).
     */
    public String getCedulaEnmascarada() {
        int len = cedula.length();
        return cedula.substring(0, 2) + "*".repeat(len - 4) + cedula.substring(len - 2);
    }

    public String getNombreFamilia() { return nombreFamilia; }
    public int getNumeroIntegrantes() { return numeroIntegrantes; }

    /**
     * Método con visibilidad de paquete (default): solo accesible dentro de 'modelo'.
     */
    void actualizarIntegrantes(int nuevosIntegrantes) {
        if (nuevosIntegrantes > 0) {
            this.numeroIntegrantes = nuevosIntegrantes;
        }
    }

    @Override
    public String toString() {
        return String.format("Beneficiario: %-20s | Cédula: %s | Integrantes: %d",
                nombreFamilia, getCedulaEnmascarada(), numeroIntegrantes);
    }
}