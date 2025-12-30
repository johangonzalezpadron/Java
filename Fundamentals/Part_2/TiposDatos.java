package Fundamentals.Part_2;

public class TiposDatos {
    public static void main(String[] args) {
        //Tipos de Datos en Java
        //-------------------Enteros-------------------Valor por default '0'
        byte tipoByte = 127; //127 es el valor maximo o podemos hacer esto "(byte)128"

        //Atajo concatenacion de cadenas
        //Atajo ----> soutv Genera el codigo de imprimir mas la cadena y el tipo de variable
        System.out.println("tipoByte = " + tipoByte);

        short tipoShort = 32000; //Solo puede almacenar hasta 16 bits
        System.out.println("tipoShort = " + tipoShort);

        int tipoInt = 2147483647; //Puede almacenar 72 bits
        System.out.println("tipoInt = " + tipoInt);

        long tipoLong = 987654321098765432L; //Puede almacenar 64 bits importante para que soporte utilizar el caracter L al final
        System.out.println("tipoLong = " + tipoLong);

        //-------------------Punto Flotante-------------------Valor por default '0.0'
        float tipoFloat = 3.14F; // Puede almacenar 32 bits F para indicar tipo float
        System.out.println("tipoFloat = " + tipoFloat);

        double tipoDouble = 3.1315D ;// Puede almacenar 64 bits D para indicar tipo float (opcional)
        System.out.println("tipoDouble = " + tipoDouble);

        //-------------------Caracter-------------------Valor por default '\u0000'
        char tipoChar = 'A'; // Caracteres del juego unicode
        System.out.println("tipoChar = " + tipoChar);
        tipoChar = 65; //65 es <=> A en el juego unicode
        System.out.println("tipoChar = " + tipoChar);

        //-------------------Booleano-------------------Valor por default 'false'
        boolean tipoBoolean =  true; //Solo puden ser 2 valore true o false
        System.out.println("tipoBoolean = " + tipoBoolean);
        tipoBoolean = false;
        System.out.println("tipoBoolean = " + tipoBoolean);

        //-------------------Tipos Object (Referencia)-------------------Valor por default 'null'

        String nombre = null;
        System.out.println("nombre = " + nombre);
        nombre = "Johan Gonzalez";
        System.out.println("nombre = " + nombre);

    }
}
