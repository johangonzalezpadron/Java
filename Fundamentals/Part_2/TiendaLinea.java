package Fundamentals.Part_2;

public class TiendaLinea {
    public static void main(String[] args) {
        //------------------Ejercicio------------------
        //Detalle del prodcuto
        System.out.println("*** Tienda en linea (Detalle Producto) ***");

        String nombreProducto = "Latop HP";
        double precioProducto = 1000.50;
        int cantidadDisponible =  15;
        boolean disponibleVenta = true;

        //Imprimir el detalle del producto
        System.out.println("nombreProducto = " + nombreProducto);
        System.out.println("precioProducto = " + precioProducto);
        System.out.println("cantidadDisponible = " + cantidadDisponible);
        System.out.println("disponibleVenta = " + disponibleVenta);

        //Modificar los valores
        nombreProducto = "Laptop HP x360 Spectre";
        precioProducto = 900.50;
        cantidadDisponible = 0;
        disponibleVenta = false;

        System.out.println();
        System.out.println("nombreProducto = " + nombreProducto);
        System.out.println("precioProducto = " + precioProducto);
        System.out.println("cantidadDisponible = " + cantidadDisponible);
        System.out.println("disponibleVenta = " + disponibleVenta);

    }
}
