/**
 * Clase que representa un Contacto en la agenda.
 * Almacena la información básica de un contacto: nombre y teléfono.
 *
 * @author David Pascual Lorenzo
 * @version 1.0
 */
public class Contacto {
    private String nombre;
    private String telefono;

    /**
     * Constructor que crea una nueva instancia de Contacto.
     *
     * @param nombre   El nombre del contacto (no debe ser nulo o vacío)
     * @param telefono El número de teléfono del contacto (no debe ser nulo o vacío)
     */
    public Contacto(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    /**
     * Obtiene el nombre del contacto.
     *
     * @return El nombre del contacto
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece o modifica el nombre del contacto.
     *
     * @param nombre El nuevo nombre para el contacto
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el número de teléfono del contacto.
     *
     * @return El número de teléfono del contacto
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Establece o modifica el número de teléfono del contacto.
     *
     * @param telefono El nuevo número de teléfono para el contacto
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Devuelve una representación en formato String del contacto.
     * El formato es: "Nombre - Teléfono"
     *
     * @return Cadena que representa al contacto con su nombre y teléfono
     */
    @Override
    public String toString() {
        return nombre + " - " + telefono;
    }
}
