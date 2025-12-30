package Fundamentals.Part_2;

public class DetalleLibro {
    public static void main(String[] args) {
        //Detalle de un libro
        String tituloLibro = "El señor de los anillos"; // Variable de tipo objeto
        int anioPublicacion = 1954;
        boolean libroDisponible = true;
        double precio = 500.50;

        //EJERCICIO
        //Imprimir las variables

        System.out.println("Titulo del libro: " + tituloLibro);
        System.out.println("Año de publicacion: " + anioPublicacion);
        System.out.println("Disponibilidad: " + libroDisponible);
        System.out.println("Precio: " + precio);

        //Modificar el titulo del libro
        tituloLibro = "El Señor de los Anillos";
        System.out.println("Titulo del libro: " + tituloLibro);
    }
}
