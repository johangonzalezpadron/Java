package Fundamentals.Part_2;

public class Variables {
    public static void main(String[] args) {
        //Variables
        int edad = 31; // Numeros enteros unicamente
        double precio = 300.40; // Numeros con decimal
        // Para Float seria de la Siguiente manera:
        // float precio = 300.40F //Con una F al final para indicar que es de tipo float o flotante
        boolean dispible = true; // True o False
        char genero; // Variable definida sin valor del tipo de 1  caracter
        genero = 'M'; // Variable anteriormente definida asignando su valor

        //DATO IMPORTANTE
        //Para definir o declarar la variable char no se usa "" si no que se usa ''


        //Aceder a las valor de las variables definidas
        System.out.println(edad); //Acediendo a la variable ya definida, sin usar comillas
        //Modificar el valor despues de la impresion
        edad=35;
        System.out.println(edad);

        //EJERICICIO
        //Imprimir las variables de precio,disponible y genero.

        //Imprimiendo Precio
        System.out.println(precio);

        //Imprimiendo Disponible
        System.out.println(dispible);

        //Imprimiendo Genero
        System.out.println(genero);
    }
}
