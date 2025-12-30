package Fundamentals.Part_2;

public class TipoVar {
    public static void main(String[] args) {
        System.out.println("*** Uso de Var en Java ***");
        //Sin el uso de var
        String nombre1 = "Juan";
        System.out.println("nombre1 = " + nombre1);
        //Con el uso de var
        var nombre2 = "Carlos";
        System.out.println("nombre2 = " + nombre2);
        //Definir otras variables usando var
        var edad = 30; //Se infiere el tipo int
        System.out.println("edad = " + edad);
        var sueldo = 500.5F; // Se infiere el tipo float
        System.out.println("sueldo = " + sueldo);
        var esCasado = false; //Se infiere el tipo boolean
        System.out.println("esCasado = " + esCasado);
        esCasado = true;
        System.out.println("esCasado = " + esCasado);
        //esCasado = "No"; //No podemos asignar un tipo distinto

        //Se debe definir su valor
        //var precio; //Esto lanza un error, tenemos que asignar un valor
        //precio = 10;

        //Se debe poder inferir el tipo de dato
        //var apllido = null; //No se puede inferir el tipo de dato



    }
}
