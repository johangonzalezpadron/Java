package Fundamentals.Part_2;

public class ReglasNombresVariables {
    public static void main(String[] args) {
        //Reglas nombres variables
        //------------------Notacion de Camello------------------
        String nombreCompleto = "Juan Carlos"; // Correcto, y buneaspracticas
        System.out.println("nombreCompleto = " + nombreCompleto);
        String NombreCompleto = "Juan Carlos 2"; //Correcto, no aplica las buenas practicas
        System.out.println("NombreCompleto = " + NombreCompleto);
        //String nombre-cliente = "Juan"; //Incorrecto
        String nombre_Cliente = "Juan"; //Correcto, no aplica las buenas practicas
        String _apellido = "Perez"; // Correcto y aceptable
        String $apellido = "Juarez"; //Correcto y aceptable
        int totPzs = 10; //Correcto, no aplica las buenas practicas
        int totalPiezas = 10; //Correcto, aplica las buenas practicas
        boolean casado = true; //Correcto, aun puede mejorar
        boolean esCasado = true; //Correcto, aplica buenas practicas
        boolean isCasado = true; //Correcto, aplica buenas practicas *
        boolean tieneSaldo = true; //Correcto, aplica buenas practicas
        boolean hasSaldo = true; //Correcto y aplica buenas practicas *


        //------------------Ejercicio------------------

        String nombreProducto = "Jabon";
        double precio = 10.50;
        int cantidadStoke =  10;
        boolean disponibilidad = true;

        System.out.println("nombreProducto = " + nombreProducto);
        System.out.println("precio = " + precio);
        System.out.println("cantidadStoke = " + cantidadStoke);
        System.out.println("Disponibilidad = " + disponibilidad);

        nombreProducto = "Sal";
        precio = 17.70;
        cantidadStoke = 15;
        disponibilidad = false;

        System.out.println("nombreProducto = " + nombreProducto);
        System.out.println("precio = " + precio);
        System.out.println("cantidadStoke = " + cantidadStoke);
        System.out.println("Disponibilidad = " + disponibilidad);

    }
}
