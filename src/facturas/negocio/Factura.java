package facturas.negocio;

public class Factura {

    private String numeropieza;
    private String descripcionpieza;
    private int cantidadcomprada;
    private double precio;

    // Constructor
    public Factura(String numeropieza, String descripcionpieza, int cantidadcomprada, double precio) {
        this.numeropieza = numeropieza;
        this.descripcionpieza = descripcionpieza;

        // Validaciones
        if (cantidadcomprada < 0) {
            this.cantidadcomprada = 0;
        } else {
            this.cantidadcomprada = cantidadcomprada;
        }

        if (precio < 0) {
            this.precio = 0.0;
        } else {
            this.precio = precio;
        }
    }

    // Getters
    public String getNumeropieza() {
        return numeropieza;
    }

    public String getDescripcionpieza() {
        return descripcionpieza;
    }

    public int getCantidadcomprada() {
        return cantidadcomprada;
    }

    public double getPrecio() {
        return precio;
    }

    // Setters con validación
    public void setCantidadcomprada(int cantidadcomprada) {
        if (cantidadcomprada < 0) {
            this.cantidadcomprada = 0;
        } else {
            this.cantidadcomprada = cantidadcomprada;
        }
    }

    public void setPrecio(double precio) {
        if (precio < 0) {
            this.precio = 0.0;
        } else {
            this.precio = precio;
        }
    }

    // Método para calcular total
    public double calcularTotal() {
        return cantidadcomprada * precio;
    }
}