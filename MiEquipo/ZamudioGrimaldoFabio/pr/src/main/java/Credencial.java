/**
 * Representa la credencial de acceso para los usuarios del IES El Caminàs.
 *
 * @author Alba Torres (AzaharTech)
 * @version 1.0.0
 */
public class Credencial {

    private final String dni;
    private int nivelAcceso;

    /**
     * Construye una credencial validando los datos obligatorios de entrada.
     *
     * @param dni Documento de identidad del usuario; no puede ser nulo ni vacío.
     * @param nivelAcceso Nivel asignado entre 1 (restringido) y 3 (total).
     * @throws IllegalArgumentException Si el DNI está vacío o el nivel fuera de rango.
     */
    public Credencial(String dni, int nivelAcceso) {
        if (dni == null || dni.isBlank() || nivelAcceso < 1 || nivelAcceso > 3) {
            throw new IllegalArgumentException("Datos de credencial no válidos.");
        }
        this.dni = dni;
        this.nivelAcceso = nivelAcceso;
    }

    /**
     * Evalúa si la credencial autoriza la apertura de un torno con un nivel dado.
     *
     * @param nivelTorno Nivel mínimo de seguridad exigido por el torno.
     * @return {@code true} si el nivel de la credencial es igual o superior; {@code false} en caso contrario.
     */
    public boolean permiteAcceso(int nivelTorno) {
        return this.nivelAcceso >= nivelTorno;
    }
}