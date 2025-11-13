package mx.edu.cesba;

import java.util.Arrays;

public class array {

    public static void main(String[] args) {

        // Sintaxis para la creación de un array:
        String[] nombres = {"Ana", "Luis", "Carlos", "Maria"};

        // Imprimir un elemento (por índice)
        System.out.println(nombres[0]); // Imprime "Ana"
        System.out.println(nombres[1]); // Imprime "Luis"
        System.out.println(nombres[2]); // Imprime "Carlos"
        System.out.println(nombres[3]); // Imprime "Maria"

        System.out.println("*****************************************************");
        int[] numeros = {40, 10, 30, 50, 20};

        Arrays.sort(numeros); // Ordena de menor a mayor

        System.out.println("Array ordenado: " + Arrays.toString(numeros));

        System.out.println("*****************************************************");

        String[] cars = {"Volvo", "BMW", "Ford", "Mazda"};
        System.out.println(cars[0]);
        System.out.println(cars[1]);
        System.out.println(cars[2]);
        System.out.println(cars[3]);

        cars[0] = "Nissan";
        System.out.println("Modificando el valor del array en el indice: 0");
        System.out.println(cars[0]);
        System.out.println(cars[1]);
        System.out.println(cars[2]);
        System.out.println(cars[3]);
        //System.out.println(cars[10]); <--
        System.out.println(cars.length);

        System.out.println("*****************************************************");
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 4};

        int resultado = Arrays.compare(a, b);

        if (resultado == 0) {
            System.out.println("Los arrays son iguales.");
        } else if (resultado < 0) {
            System.out.println("El primer array es menor que el segundo.");
        } else {
            System.out.println("El primer array es mayor que el segundo.");
        }
    }

}
