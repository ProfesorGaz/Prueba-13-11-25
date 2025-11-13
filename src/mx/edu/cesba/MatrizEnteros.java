package mx.edu.cesba;

public class MatrizEnteros {

    public static void main(String[] args) {

        int[][] numeros = { 
            {1, 2, 3}, 
            {4, 5, 6},  
            {7, 8, 9},   
            {10, 11, 12}  };

        for (int i = 0; i < numeros.length; i++) { // Recorre filas

            for (int j = 0; j < numeros[i].length; j++) { // Recorre columnas

                System.out.print(numeros[i][j] + " ");
            }
            System.out.println(); // Salto de línea al terminar cada fila
        }

        System.out.println("Ejemplo de como obtener la posicion del punto en la matriz:" + numeros[1][1]);
    }
}
