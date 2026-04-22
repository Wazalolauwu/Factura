package facturas.interfaz;

import facturas.negocio.Factura;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese número de pieza: ");
        String numero = sc.nextLine();

        System.out.print("Ingrese descripción: ");
        String descripcion = sc.nextLine();

        System.out.print("Ingrese cantidad: ");
        int cantidad = sc.nextInt();

        System.out.print("Ingrese precio: ");
        double precio = sc.nextDouble();

        // Crear objeto
        Factura factura = new Factura(numero, descripcion, cantidad, precio);

        // Mostrar datos
        System.out.println("\n--- FACTURA ---");
        System.out.println("Pieza: " + factura.getNumeropieza());
        System.out.println("Descripción: " + factura.getDescripcionpieza());
        System.out.println("Cantidad: " + factura.getCantidadcomprada());
        System.out.println("Precio: " + factura.getPrecio());

        // Total
        System.out.println("Total: " + factura.calcularTotal());
    }
}