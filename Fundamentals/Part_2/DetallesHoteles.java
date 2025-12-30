package Fundamentals.Part_2;

public class DetallesHoteles {
    public static void main(String[] args) {
        System.out.println("*** Sistema de reserva de Hoteles ***");

        //Definimos Variables
        var nombreCliente = "Juan Perez";
        var diasEstancia = 5;
        var tarifaDiaria = 115.5;
        var hasVistaAlMar = false;

        //Mostrar el detalle de la reserva
        System.out.println("nombreCliente = " + nombreCliente);
        System.out.println("diasEstancia = " + diasEstancia);
        System.out.println("tarifaDiaria = " + tarifaDiaria);
        System.out.println("hasVista = " + hasVistaAlMar);

        //Modificamos algunos Valores
        nombreCliente = "Juanita Guzman";
        diasEstancia = 7;
        tarifaDiaria = 250.50;
        hasVistaAlMar = true;

        System.out.println();
        System.out.println("Nuevos datos de la reservacion: ");
        System.out.println("nombreCliente = " + nombreCliente);
        System.out.println("diasEstancia = " + diasEstancia);
        System.out.println("tarifaDiaria = " + tarifaDiaria);
        System.out.println("hasVista = " + hasVistaAlMar);
    }
}
