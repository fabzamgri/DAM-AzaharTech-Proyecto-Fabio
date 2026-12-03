/**
 * Representa un producto de catalogo con control de precio y stock.
 * (Este codigo es de pruebas, no tiene nada que ver con cualquier otro proyecto)
 *
 * @author Fabio Zamudio
 * @version 1.0
 */
public class Producto {

    private String nombre;
    private double precio;
    private int stock;

    /**
     * Crea una nueva instancia de {@code Producto} validando sus datos iniciales.
     * Abrir por target/site/docs/Producto.html -> Open -> in browser
     *
     * @param nombre nombre del producto; no puede ser nulo ni estar vacio
     * @param precio precio unitario en euros; debe ser mayor o igual que {@code 0.0}
     * @param stock  unidades disponibles iniciales; debe ser mayor o igual que {@code 0}
     * @throws IllegalArgumentException si {@code nombre} esta vacio/nulo, {@code precio < 0}
     *                                  o {@code stock < 0}
     */
    public Producto(String nombre, double precio, int stock) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        if (precio < 0.0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("El stock inicial no puede ser negativo.");
        }
        this.nombre = nombre.trim();
        this.precio = precio;
        this.stock = stock;
    }

    /**
     * Aplica un porcentaje de descuento al precio actual del producto.
     *
     * @param porcentaje porcentaje a descontar; rango valido entre {@code 0.0} y {@code 100.0}
     *                   (ambos inclusive)
     * @return el nuevo precio tras aplicar el descuento (mayor o igual que {@code 0.0})
     * @throws IllegalArgumentException si {@code porcentaje} es menor que {@code 0.0}
     *                                  o mayor que {@code 100.0}
     */
    public double aplicarDescuento(double porcentaje) {
        if (porcentaje < 0.0 || porcentaje > 100.0) {
            throw new IllegalArgumentException(
                    "El porcentaje de descuento debe estar entre 0 y 100."
            );
        }
        this.precio = this.precio * (1.0 - (porcentaje / 100.0));
        return this.precio;
    }

    /**
     * Descuenta unidades del stock disponible al realizar una venta.
     *
     * @param cantidad numero de unidades a vender; debe ser mayor que {@code 0}
     * @return el stock restante tras la venta (mayor o igual que {@code 0})
     * @throws IllegalArgumentException si {@code cantidad} es menor o igual que {@code 0}
     * @throws IllegalStateException    si {@code cantidad} supera el stock disponible actual
     */
    public int vender(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a vender debe ser mayor que 0.");
        }
        if (cantidad > this.stock) {
            throw new IllegalStateException(
                    "Stock insuficiente. Disponible: " + this.stock + ", solicitado: " + cantidad
            );
        }
        this.stock -= cantidad;
        return this.stock;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }
}